package com.example.ccbusinesslogic.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TaskUpdateRequestDTO {
    @NotBlank
    @Size(max = 120)
    private String title;

    @NotBlank @Size(max = 2000)
    private String description;

    @Min(1) @Max(5)
    private int difficulty;

    @Min(1) @Max(5)
    private int urgency;

    // getters/setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDifficulty() { return difficulty; }
    public void setDifficulty(int difficulty) { this.difficulty = difficulty; }

    public int getUrgency() { return urgency; }
    public void setUrgency(int urgency) { this.urgency = urgency; }
}
