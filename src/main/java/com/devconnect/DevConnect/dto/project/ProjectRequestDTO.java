package com.devconnect.DevConnect.dto.project;
import java.util.List;
public record ProjectRequestDTO(String projectTitle, String description, String githubUrl,
 Long ownerDeveloperId, List<Long> techStackIds) {}
