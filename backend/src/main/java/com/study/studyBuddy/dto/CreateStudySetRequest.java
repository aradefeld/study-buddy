package com.study.studyBuddy.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateStudySetRequest(
    @NotBlank String title,
    String description,
    @NotEmpty List<@Valid TermRequest> terms
) {}
