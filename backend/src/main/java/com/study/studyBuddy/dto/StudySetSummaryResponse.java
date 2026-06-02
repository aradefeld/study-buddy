package com.study.studyBuddy.dto;

import java.time.OffsetDateTime;

public record StudySetSummaryResponse(
    Long id,
    String title,
    String description,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}
