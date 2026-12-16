package com.devconnect.DevConnect.service.Impl;
import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
 private final ProjectRepository projects;private final DeveloperRepository developers;private final SkillRepository skills;
 public ProjectServiceImpl(ProjectRepository p,DeveloperRepository d,SkillRepository s){projects=p;developers=d;skills=s;}
 private Project get(Long id){return projects.findById(id).orElseThrow(()->new ResourceNotFoundException("Project","id",id));}
 private Developer owner(Long id){return developers.findById(id).orElseThrow(()->new ResourceNotFoundException("Developer","id",id));}
 private List<Skill> resolveSkills(List<Long> ids) {
  if (ids == null) return new ArrayList<>();
  List<Skill> found = skills.findAllById(ids);
  if (found.size() != new HashSet<>(ids).size()) {
   Set<Long> foundIds = new HashSet<>();
   found.forEach(skill -> foundIds.add(skill.getId()));
   List<Long> missing = ids.stream().filter(id -> !foundIds.contains(id)).distinct().toList();
   throw new ResourceNotFoundException("Skill", "id(s)", missing);
  }
  return new ArrayList<>(found);
 }
 private void apply(Project p,ProjectRequestDTO r){
  if(r.projectTitle()==null||r.projectTitle().isBlank()||r.description()==null||r.description().isBlank()||r.ownerDeveloperId()==null)throw new IllegalArgumentException("projectTitle, description and ownerDeveloperId are required");
  p.setProjectTitle(r.projectTitle());p.setDescription(r.description());p.setGithubUrl(r.githubUrl());p.setOwner(owner(r.ownerDeveloperId()));
  p.setTechStack(resolveSkills(r.techStackIds()));
 }
 public List<ProjectResponseDTO> getAllProjects(){return projects.findAll().stream().map(ProjectResponseDTO::from).toList();}
 public ProjectResponseDTO getProjectById(Long id){return ProjectResponseDTO.from(get(id));}
 public List<ProjectResponseDTO> getProjectsBySkill(String skill){return projects.findDistinctBySkill(skill).stream().map(ProjectResponseDTO::from).toList();}
 public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id){owner(id);return projects.findDistinctByDeveloperId(id).stream().map(ProjectResponseDTO::from).toList();}
 public ProjectResponseDTO createProject(ProjectRequestDTO r){Project p=new Project();apply(p,r);return ProjectResponseDTO.from(projects.save(p));}
 public ProjectResponseDTO replaceProject(Long id,ProjectRequestDTO r){Project p=get(id);apply(p,r);return ProjectResponseDTO.from(projects.save(p));}
 public ProjectResponseDTO updateProject(Long id,ProjectPatchDTO r){
  Project p=get(id);if(r.projectTitle()!=null)p.setProjectTitle(r.projectTitle());if(r.description()!=null)p.setDescription(r.description());
  if(r.githubUrl()!=null)p.setGithubUrl(r.githubUrl());if(r.ownerDeveloperId()!=null)p.setOwner(owner(r.ownerDeveloperId()));
  if(r.techStackIds()!=null)p.setTechStack(resolveSkills(r.techStackIds()));
  return ProjectResponseDTO.from(projects.save(p));
 }
}
