package com.tur4b.service;

import com.tur4b.model.Comment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Slf4j
@Service
public class CommentService {

    private final WebClient commentWebClient;

    public CommentService(WebClient.Builder webClientBuilder) {
        this.commentWebClient = webClientBuilder
                .baseUrl("https://jsonplaceholder.typicode.com/comments")
                .build();
    }

    public Flux<Comment> getCommentsByPostId(Integer postId) {
        return commentWebClient.get()
                .uri("?postId={postId}", postId)
                .retrieve()
                .bodyToFlux(Comment.class);
    }
}
