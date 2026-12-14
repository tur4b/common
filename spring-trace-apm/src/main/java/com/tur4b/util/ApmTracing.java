package com.tur4b.util;

import co.elastic.apm.api.ElasticApm;
import co.elastic.apm.api.Span;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.SignalType;

import java.util.function.Function;

@Component
public class ApmTracing {

    private static final String SPAN_TYPE = "app";
    private static final String SPAN_SUBTYPE = "custom";
    private static final String SPAN_ACTION = "operation";

    // Create a span under the currently active transaction/span.
    public <T> Mono<T> traceMono(
            String name,
            Function<Span, Mono<T>> operation) {

        return Mono.defer(() ->
                traceMono(ElasticApm.currentSpan(), name, operation)
        );
    }

    // Create a child span under an explicitly supplied parent.
    public <T> Mono<T> traceMono(
            Span parent,
            String name,
            Function<Span, Mono<T>> operation) {

        return Mono.defer(() -> {
            Span span = createSpan(parent, name);

            return Mono.defer(() -> operation.apply(span))
                    .doFinally(signal -> endSpan(span, signal));
        });
    }

    public <T> Flux<T> traceFlux(
            String name,
            Function<Span, Flux<T>> operation) {

        return Flux.defer(() ->
                traceFlux(ElasticApm.currentSpan(), name, operation)
        );
    }

    public <T> Flux<T> traceFlux(
            Span parent,
            String name,
            Function<Span, Flux<T>> operation) {

        return Flux.defer(() -> {
            Span span = createSpan(parent, name);

            return Flux.defer(() -> operation.apply(span))
                    .doFinally(signal -> endSpan(span, signal));
        });
    }

    private Span createSpan(Span parent, String name) {
        Span span = parent.startSpan(
                SPAN_TYPE,
                SPAN_SUBTYPE,
                SPAN_ACTION
        );

        span.setName(name);
        return span;
    }

    private void endSpan(Span span, SignalType signal) {
        span.end();
    }

    // Temporarily attach the custom span ID to a log event.
    public void withSpanId(Span span, Runnable action) {

        String previousSpanId = MDC.get("span.id");
        String currentSpanId = span.getId();

        try {
            if (currentSpanId == null) {
                MDC.remove("span.id");
            } else {
                MDC.put("span.id", currentSpanId);
            }

            action.run();

        } finally {
            if (previousSpanId == null) {
                MDC.remove("span.id");
            } else {
                MDC.put("span.id", previousSpanId);
            }
        }
    }
}