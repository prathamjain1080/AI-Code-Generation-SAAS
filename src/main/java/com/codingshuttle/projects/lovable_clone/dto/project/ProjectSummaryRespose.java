package com.codingshuttle.projects.lovable_clone.dto.project;

import java.time.Instant;

public record ProjectSummaryRespose(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt
) {
}
