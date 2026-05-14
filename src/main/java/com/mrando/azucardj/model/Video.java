package com.mrando.azucardj.model;

import com.mrando.azucardj.DTO.VideoDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Videos")
public class Video {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String name;
  @Column(unique = true)
  private String url;

  public Video() {
  }

  public Video(Integer id, String name, String url) {
    this.id = id;
    this.name = name;
    this.url = url;
  }

  public Integer getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getUrl() {
    return url;
  }

  public Video update(Video video) {
    this.name = video.getName();
    this.url = video.getUrl();
    return this;
  }

  public Video update(VideoDTO video) {
    this.name = video.name();
    this.url = video.url();
    return this;
  }

  public String toString() {
    return "Video{" +
      "id=" + id +
      ", nameVideo='" + name + '\'' +
      ", url='" + url + '\'' +
      '}';
  }

}
