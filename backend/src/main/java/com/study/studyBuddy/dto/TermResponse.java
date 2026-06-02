package com.study.studyBuddy.dto;

public record TermResponse(
    Long id,
    String question,
    String answer,
    int sortOrder
) {}
