package com.dev.tennisscoreboard.dto;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class PageResponseDto<T> {
    List<T> data;
    int currentPage;
    int pageSize;
    long totalElements;
    int totalPages;
}
