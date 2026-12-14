package com.tur4b.model;

public record Post(
        Integer id,
        Integer userId,
        String title,
        String body
) {
}
