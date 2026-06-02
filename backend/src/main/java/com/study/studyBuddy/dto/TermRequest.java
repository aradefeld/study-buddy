package com.study.studyBuddy.dto;

import jakarta.validation.constraints.NotBlank;

public record TermRequest(
    @NotBlank String question,
    @NotBlank String answer,
    Integer sortOrder
) {}
