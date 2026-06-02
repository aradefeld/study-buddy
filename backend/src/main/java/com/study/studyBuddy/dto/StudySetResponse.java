package com.study.studyBuddy.dto;

import java.time.OffsetDateTime;
import java.util.List;

public record StudySetResponse(
    Long id,
    String title,
    String description,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt,
    List<TermResponse> terms
) {}
