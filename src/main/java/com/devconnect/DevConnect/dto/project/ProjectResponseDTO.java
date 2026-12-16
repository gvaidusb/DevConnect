package com.devconnect.DevConnect.dto.project;
import com.devconnect.DevConnect.model.Project;
import java.time.LocalDateTime;
import java.util.List;
public record ProjectResponseDTO(Long id, String projectTitle, String description, String githubUrl,
 Long ownerDeveloperId, String ownerName, List<String> techStack, LocalDateTime createdAt) {
 public static ProjectResponseDTO from(Project p) {
  return new ProjectResponseDTO(p.getProjectId(),p.getProjectTitle(),p.getDescription(),p.getGithubUrl(),
   p.getOwner()==null?null:p.getOwner().getDeveloperId(),p.getOwner()==null?null:p.getOwner().getName(),
   p.getTechStack()==null?List.of():p.getTechStack().stream().map(s->s.getName()).sorted().toList(),p.getCreatedAt());
 }
}
