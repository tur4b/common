package com.tur4b.service;

import co.elastic.apm.api.CaptureSpan;
import co.elastic.apm.api.ElasticApm;
import co.elastic.apm.api.Scope;
import co.elastic.apm.api.Span;
import com.tur4b.model.Post;
import com.tur4b.util.ApmTracing;
import com.tur4b.util.SpanMdc;
import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Publisher;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

@Slf4j
@Service
public class PostService {

    private final WebClient postWebClient;
    private final CommentService commentService;
    private final ApmTracing apmTracing;

    public PostService(WebClient.Builder webClientBuilder, CommentService commentService, ApmTracing apmTracing) {
        this.postWebClient = webClientBuilder
                .baseUrl("https://jsonplaceholder.typicode.com/posts")
                .build();
        this.commentService = commentService;
        this.apmTracing = apmTracing;
    }

    public Flux<Post> getPosts() {
        log.info("Fetching posts from external API");
        return postWebClient.get()
                .retrieve()
                .bodyToFlux(Post.class);
    }
    public Mono<Post> getPostById(Integer postId) {
        log.info("Fetching post with ID: {}", postId);
        return postWebClient.get()
                .uri("/{id}", postId)
                .retrieve()
                .bodyToMono(Post.class);
    }

    public void complexOperation() {
        log.info("Complex operation started");

        // get random postId for demonstration
        int postId = new Random().nextInt(5) + 1;

        log.info("Randomly selected postId: {}", postId);
        // send getPostById request
        getPostById(postId)
                .subscribe(post -> log.info("Fetched post: {}", post));

        commentService.getCommentsByPostId(postId)
                .subscribe(comment -> log.info("Fetched comment: {}", comment));

        log.info("Complex operation completed");
    }

    public Mono<Void> complexOperation2() {

        return apmTracing.traceMono(
                "complex-operation-2",
                operationSpan -> {

                    apmTracing.withSpanId(operationSpan,
                            () -> log.info("Complex operation started"));

                    return apmTracing.traceMono(
                                    operationSpan,
                                    "generate-random-post-id",
                                    generatorSpan ->

                                            Mono.fromSupplier(
                                                            () -> ThreadLocalRandom.current()
                                                                    .nextInt(1, 6)
                                                    )
                                                    .doOnNext(postId -> {
                                                        generatorSpan.setLabel("post.id", postId);

                                                        apmTracing.withSpanId(generatorSpan,
                                                                () -> log.info("Randomly selected postId: {}", postId));
                                                    })
                            )
                            .flatMap(postId -> Mono.when(

                                    // Fetch post
                                    apmTracing.traceMono(
                                            operationSpan,
                                            "fetch-post",
                                            postSpan ->
                                                    getPostById(postId)
                                                            .doOnNext(post ->
                                                                    apmTracing.withSpanId(
                                                                            postSpan,
                                                                            () -> log.info("Fetched post: {}", post)
                                                                    )
                                                            )
                                                            .doOnError(postSpan::captureException)
                                    ).then(),

                                    // Fetch comments
                                    apmTracing.traceFlux(
                                            operationSpan,
                                            "fetch-comments",
                                            commentsSpan ->
                                                    commentService.getCommentsByPostId(postId)
                                                            .doOnNext(comment ->
                                                                    apmTracing.withSpanId(
                                                                            commentsSpan,
                                                                            () -> log.info(
                                                                                    "Fetched comment: {}",
                                                                                    comment
                                                                            )
                                                                    )
                                                            )
                                                            .doOnError(commentsSpan::captureException)
                                    ).then()
                            ))
                            .doOnSuccess(ignored ->
                                    apmTracing.withSpanId(
                                            operationSpan,
                                            () -> log.info("Complex operation completed")
                                    )
                            )
                            .doOnError(error ->
                                    apmTracing.withSpanId(
                                            operationSpan,
                                            () -> log.error("Complex operation failed", error)
                                    )
                            );
                }
        );
    }

    @CaptureSpan(value = "do-something", type = "custom")
    public void doSomething() {
        log.info("Doing something...");
    }

}
