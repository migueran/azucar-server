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

    public Object toEntity() {
      Video video = new Video();
      video.setId(this.id);
      video.setName(this.name);
      video.setUrl(this.url);
      return video;
    }
  }


