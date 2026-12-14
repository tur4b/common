package com.tur4b.controller;

import com.tur4b.model.Post;
import com.tur4b.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    @GetMapping
    public Flux<Post> getAllPosts() {
        return postService.getPosts();
    }

    @GetMapping("/{id}")
    public Mono<Post> getPostById(@PathVariable Integer id) {
        return postService.getPostById(id);
    }

    @GetMapping("/complex-operation")
    public void complexOperation() {
        postService.complexOperation();
    }

    @GetMapping("/complex-operation2")
    public void complexOperation2() {
        postService.complexOperation2()
                .subscribe();
    }

    @GetMapping("/do-something")
    public void doSomething() {
        postService.doSomething();
    }

}
