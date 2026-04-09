package com.placement.service;

import com.placement.dto.AnnouncementDTO;
import com.placement.exception.ResourceNotFoundException;
import com.placement.model.Announcement;
import com.placement.model.User;
import com.placement.repository.AnnouncementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementDTO.Response create(AnnouncementDTO.Request request, User postedBy) {
        Announcement announcement = Announcement.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .postedBy(postedBy)
                .postedAt(LocalDateTime.now())
                .build();
        return mapToResponse(announcementRepository.save(announcement));
    }

    public List<AnnouncementDTO.Response> getAll() {
        return announcementRepository.findAllByOrderByPostedAtDesc()
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void delete(Long id) {
        Announcement a = announcementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Announcement not found"));
        announcementRepository.delete(a);
    }

    private AnnouncementDTO.Response mapToResponse(Announcement a) {
        AnnouncementDTO.Response res = new AnnouncementDTO.Response();
        res.setId(a.getId());
        res.setTitle(a.getTitle());
        res.setContent(a.getContent());
        res.setPostedBy(a.getPostedBy().getName());
        res.setPostedAt(a.getPostedAt());
        return res;
    }
}
