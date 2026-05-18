package com.mrando.azucardj.service.Interfaces;

import java.util.List;

import com.mrando.azucardj.DTO.VideoDTO;

public interface IVideosService {
    List<VideoDTO> fetch();
    VideoDTO save(VideoDTO videoUrl);
    VideoDTO findById(Integer idVideo);
    VideoDTO findByName(String name);
    void delete(Integer id);
}