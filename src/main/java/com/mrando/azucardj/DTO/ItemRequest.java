package com.mrando.azucardj.DTO;

public record ItemRequest(
    Integer themeId,
    Integer djListId,
    int initTime,
    int endTime
) {}

