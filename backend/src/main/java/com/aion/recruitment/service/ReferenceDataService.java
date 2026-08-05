package com.aion.recruitment.service;
import com.aion.recruitment.dto.*; import com.aion.recruitment.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional(readOnly=true)
public class ReferenceDataService {
 private final ProgramRepository programs;private final FacultyRepository faculty;private final RecruiterRepository recruiters;public ReferenceDataService(ProgramRepository p,FacultyRepository f,RecruiterRepository r){programs=p;faculty=f;recruiters=r;}
 public List<ReferenceResponse> programs(){return programs.findAllByActiveTrueOrderByName().stream().map(x->new ReferenceResponse(x.getId(),x.getCode(),x.getName())).toList();}
 public List<FacultyResponse> faculty(){return faculty.findAllByActiveTrueOrderByName().stream().map(x->new FacultyResponse(x.getId(),x.getName(),x.getDepartment(),x.getDesignation())).toList();}
 public List<RecruiterResponse> recruiters(){return recruiters.findAllByActiveTrueOrderByName().stream().map(x->new RecruiterResponse(x.getId(),x.getName(),x.getOrganization(),x.getContactEmail())).toList();}
}
