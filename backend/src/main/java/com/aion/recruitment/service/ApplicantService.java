package com.aion.recruitment.service;
import com.aion.recruitment.domain.Applicant; import com.aion.recruitment.dto.*; import com.aion.recruitment.exception.ConflictException; import com.aion.recruitment.repository.ApplicantRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class ApplicantService {
 private final ApplicantRepository repository; public ApplicantService(ApplicantRepository repository){this.repository=repository;}
 @Transactional public ApplicantResponse register(ApplicantRequest request){if(repository.findByEmailIgnoreCase(request.email()).isPresent())throw new ConflictException("An applicant with this email already exists"); return toResponse(repository.save(toEntity(request)));}
 Applicant resolveForApplication(ApplicantRequest request){return repository.findByEmailIgnoreCase(request.email()).orElseGet(()->repository.save(toEntity(request)));}
 void apply(Applicant a,ApplicantRequest r){a.setName(r.name().trim());a.setEmail(r.email().trim().toLowerCase());a.setPhone(r.phone().trim());a.setQualification(r.qualification().trim());a.setPercentage(r.percentage());a.setExperienceMonths(r.experienceMonths());a.setCollegeName(trim(r.collegeName()));a.setDepartment(trim(r.department()));}
 private Applicant toEntity(ApplicantRequest r){Applicant a=new Applicant();apply(a,r);return a;} private String trim(String s){return s==null?null:s.trim();}
 public ApplicantResponse toResponse(Applicant a){return new ApplicantResponse(a.getId(),a.getName(),a.getEmail(),a.getPhone(),a.getQualification(),a.getPercentage(),a.getExperienceMonths(),a.getCollegeName(),a.getDepartment(),a.getCreatedAt());}
}
