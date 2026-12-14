package com.tur4b.util;

import co.elastic.apm.api.Span;
import org.slf4j.MDC;
import org.springframework.util.StringUtils;

public final class SpanMdc {

    private SpanMdc() {
    }

    public static void runWithSpanId(Span span, Runnable logAction) {
        String previousSpanId = MDC.get("span.id");
        String spanId = span.getId();

        try {
            if (StringUtils.hasText(spanId)) {
                MDC.put("span.id", spanId);
            }

            logAction.run();
        } finally {
            if (previousSpanId == null) {
                MDC.remove("span.id");
            } else {
                MDC.put("span.id", previousSpanId);
            }
        }
    }
}