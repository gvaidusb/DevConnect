package com.devconnect.DevConnect.dto.developer;
import com.devconnect.DevConnect.model.Developer;
import java.time.LocalDateTime;
import java.util.List;
public record DeveloperResponseDTO(Long id, String name, String email, String phoneNumber, String bio,
 Double yearsOfExperience, String githubUrl, String linkedinUrl, List<String> skills,
 int activeProjectCount, LocalDateTime createdAt, LocalDateTime updatedAt) {
 public static DeveloperResponseDTO from(Developer d) {
  return new DeveloperResponseDTO(d.getDeveloperId(),d.getName(),d.getEmail(),d.getPhoneNumber(),d.getBio(),
   d.getYearsOfExperience(),d.getGitHubURL(),d.getLinkedInURL(),
   d.getSkills()==null?List.of():d.getSkills().stream().map(s->s.getName()).sorted().toList(),
   d.getProjectsOwned()==null?0:d.getProjectsOwned().size(),d.getCreatedAt(),d.getUpdatedAt());
 }
}
