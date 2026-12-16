package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
 private final ProjectService service;
 public ProjectController(ProjectService service){this.service=service;}
 @GetMapping public ResponseEntity<List<ProjectResponseDTO>> all(){return ResponseEntity.ok(service.getAllProjects());}
 @GetMapping("/{id}") public ResponseEntity<ProjectResponseDTO> one(@PathVariable Long id){return ResponseEntity.ok(service.getProjectById(id));}
 @GetMapping("/search") public ResponseEntity<List<ProjectResponseDTO>> search(@RequestParam String skill){return ResponseEntity.ok(service.getProjectsBySkill(skill));}
 @GetMapping("/developers/{id}") public ResponseEntity<List<ProjectResponseDTO>> byDeveloper(@PathVariable Long id){return ResponseEntity.ok(service.getProjectsByDeveloperId(id));}
 @PostMapping public ResponseEntity<ProjectResponseDTO> create(@RequestBody ProjectRequestDTO r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(r));}
 @PutMapping("/{id}") public ResponseEntity<ProjectResponseDTO> replace(@PathVariable Long id,@RequestBody ProjectRequestDTO r){return ResponseEntity.ok(service.replaceProject(id,r));}
 @PatchMapping("/{id}") public ResponseEntity<ProjectResponseDTO> patch(@PathVariable Long id,@RequestBody ProjectPatchDTO r){return ResponseEntity.ok(service.updateProject(id,r));}
}
