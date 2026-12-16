package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {
 private final DeveloperService service;
 public DeveloperController(DeveloperService service){this.service=service;}
 @GetMapping public ResponseEntity<List<DeveloperResponseDTO>> all(){return ResponseEntity.ok(service.getAllDevelopers());}
 @GetMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> one(@PathVariable Long id){return ResponseEntity.ok(service.getDeveloperById(id));}
 @GetMapping("/search") public ResponseEntity<List<DeveloperResponseDTO>> search(@RequestParam String skill){return ResponseEntity.ok(service.getDevelopersBySkill(skill));}
 @PostMapping public ResponseEntity<DeveloperResponseDTO> create(@RequestBody DeveloperRequestDTO r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createDeveloper(r));}
 @PutMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> replace(@PathVariable Long id,@RequestBody DeveloperRequestDTO r){return ResponseEntity.ok(service.replaceDeveloper(id,r));}
 @PatchMapping("/{id}") public ResponseEntity<DeveloperResponseDTO> patch(@PathVariable Long id,@RequestBody DeveloperPatchDTO r){return ResponseEntity.ok(service.updateDeveloper(id,r));}
}
