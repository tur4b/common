package com.tur4b.model;

public record Comment(
        Integer postId,
        Integer id,
        String name,
        String email,
        String body
) {
}
