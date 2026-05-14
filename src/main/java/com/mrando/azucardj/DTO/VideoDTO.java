package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Video;

  public record VideoDTO(
      Integer id,
      String name,
      String url
  ) {
    public VideoDTO(Video video) {
        this(
          video.getId(),
          video.getName(),
          video.getUrl()
        );
    }
  }


