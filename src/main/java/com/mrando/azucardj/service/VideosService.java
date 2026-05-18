package com.mrando.azucardj.service;

import java.util.List;

import com.mrando.azucardj.DTO.VideoDTO;
import com.mrando.azucardj.model.Video;
import com.mrando.azucardj.repository.VideosRepository;
import com.mrando.azucardj.service.Interfaces.IVideosService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VideosService implements IVideosService {

    @Autowired
    private VideosRepository videoRepository;

    @Override
    public List<VideoDTO> fetch() {
        return videoRepository.findAll().stream().map(VideoDTO::new).toList();
    }

    @Override
    public VideoDTO findById(Integer idVideo) {
        return videoRepository.findById(idVideo).map(
            VideoDTO::new
        ).orElse(null);
    }

    @Override
    public VideoDTO findByName(String name) {
        Video video = videoRepository.findByName(name);
        return video != null ? new VideoDTO(video) : null;
    }

    @Override
    public VideoDTO save(VideoDTO videoDTO) {
        Video newVideo = new Video();
         if(videoDTO.id() != null && videoDTO.id() != 0) {
            newVideo = videoRepository.findById(videoDTO.id())
            .orElseThrow(() -> new RuntimeException("Video no encontrado"));
        } else if (videoDTO.url() != null && !videoDTO.url().isEmpty()) {
            newVideo = videoRepository.findByUrl(videoDTO.url());
        } else {
            newVideo = new Video( null, videoDTO.name(), videoDTO.url());
            newVideo = videoRepository.save(newVideo);
        }
        Video savedVideo = videoRepository.save(newVideo);
        return new VideoDTO(savedVideo);
    }

    @Override
    public void delete(Integer id) {
        if (!videoRepository.existsById(id)) {
            throw new RuntimeException("Video no encontrado");
        }
        videoRepository.deleteById(id);
    }

}
