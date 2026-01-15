package com.crud.taskManager.dto;

public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;

    public TaskResponseDTO(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
