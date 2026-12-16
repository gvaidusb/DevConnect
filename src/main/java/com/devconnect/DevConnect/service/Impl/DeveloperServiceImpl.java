package com.devconnect.DevConnect.service.Impl;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
 private final DeveloperRepository developers; private final SkillRepository skills;
 public DeveloperServiceImpl(DeveloperRepository d,SkillRepository s){this.developers=d;this.skills=s;}
 private Developer get(Long id){return developers.findById(id).orElseThrow(()->new ResourceNotFoundException("Developer","id",id));}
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
 private void apply(Developer d, DeveloperRequestDTO r, boolean create){
  if(r.name()==null||r.name().isBlank()||r.email()==null||r.email().isBlank()||r.phoneNumber()==null||r.phoneNumber().isBlank()||r.bio()==null||r.bio().isBlank())
   throw new IllegalArgumentException("name, email, phoneNumber and bio are required");
  if(r.yearsOfExperience()!=null && (r.yearsOfExperience()<0 || r.yearsOfExperience()>60)) throw new IllegalArgumentException("yearsOfExperience must be between 0 and 60");
  if((create||!Objects.equals(d.getEmail(),r.email()))&&developers.findByEmail(r.email()).isPresent()) throw new IllegalStateException("Email already exists");
  if ((create && developers.existsByEmailOrPhoneNumber("__never__", r.phoneNumber()))
      || (!create && !Objects.equals(d.getPhoneNumber(), r.phoneNumber())
      && developers.existsByPhoneNumberAndDeveloperIdNot(r.phoneNumber(), d.getDeveloperId())))
   throw new IllegalStateException("Phone number already exists");
  d.setName(r.name());d.setEmail(r.email());d.setPhoneNumber(r.phoneNumber());d.setBio(r.bio());
  d.setGitHubURL(r.githubUrl());d.setLinkedInURL(r.linkedInUrl());d.setYearsOfExperience(r.yearsOfExperience());
  d.setSkills(resolveSkills(r.skillIds()));
 }
 public List<DeveloperResponseDTO> getAllDevelopers(){return developers.findAll().stream().map(DeveloperResponseDTO::from).toList();}
 public DeveloperResponseDTO getDeveloperById(Long id){return DeveloperResponseDTO.from(get(id));}
 public List<DeveloperResponseDTO> getDevelopersBySkill(String skill){return developers.findDistinctBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();}
 public DeveloperResponseDTO createDeveloper(DeveloperRequestDTO r){Developer d=new Developer();apply(d,r,true);return DeveloperResponseDTO.from(developers.save(d));}
 public DeveloperResponseDTO replaceDeveloper(Long id,DeveloperRequestDTO r){Developer d=get(id);apply(d,r,false);return DeveloperResponseDTO.from(developers.save(d));}
 public DeveloperResponseDTO updateDeveloper(Long id,DeveloperPatchDTO r){
  Developer d=get(id);
  if(r.name()!=null)d.setName(r.name()); if(r.email()!=null){if(developers.existsByEmailAndDeveloperIdNot(r.email(),id))throw new IllegalStateException("Email already exists");d.setEmail(r.email());}
  if(r.phoneNumber()!=null){if(developers.existsByPhoneNumberAndDeveloperIdNot(r.phoneNumber(),id))throw new IllegalStateException("Phone number already exists");d.setPhoneNumber(r.phoneNumber());}
  if(r.bio()!=null)d.setBio(r.bio());if(r.githubUrl()!=null)d.setGitHubURL(r.githubUrl());if(r.linkedInUrl()!=null)d.setLinkedInURL(r.linkedInUrl());
  if(r.yearsOfExperience()!=null)d.setYearsOfExperience(r.yearsOfExperience());
  if(r.skillIds()!=null)d.setSkills(resolveSkills(r.skillIds()));
  return DeveloperResponseDTO.from(developers.save(d));
 }
}
