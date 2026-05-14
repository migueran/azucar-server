package com.mrando.azucardj.service.Interfaces;

import java.util.List;

import com.mrando.azucardj.DTO.VideoDTO;
import com.mrando.azucardj.model.Video;

public interface IVideosService {
    List<Video> fetch();
    VideoDTO save(VideoDTO videoUrl);
    Video findById(Integer idVideo);
    Video findByName(String name);
    void delete(Integer id);
}