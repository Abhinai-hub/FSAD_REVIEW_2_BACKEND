package com.placement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

public class AnnouncementDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Content is required")
        private String content;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String content;
        private String postedBy;
        private LocalDateTime postedAt;
    }
}
