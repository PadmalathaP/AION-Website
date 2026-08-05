package com.aion.recruitment.service;

import com.aion.recruitment.domain.*;
import com.aion.recruitment.dto.*;
import com.aion.recruitment.exception.*;
import com.aion.recruitment.repository.*;
import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import java.math.BigDecimal;

@Service
public class ApplicationService {
 public static final BigDecimal APPLICATION_FEE = new BigDecimal("500.00");
 private static final Logger log=LoggerFactory.getLogger(ApplicationService.class);
 private final ApplicationRepository applications; private final ProgramRepository programs; private final PaymentRepository payments; private final ApplicantService applicants; private final EligibilityService eligibility; private final ApplicationNumberGenerator numbers;
 public ApplicationService(ApplicationRepository a,ProgramRepository p,PaymentRepository pay,ApplicantService aps,EligibilityService e,ApplicationNumberGenerator n){applications=a;programs=p;payments=pay;applicants=aps;eligibility=e;numbers=n;}

 @Transactional public ApplicationResponse submit(ApplicationSubmitRequest r){
  Program program=activeProgram(r.programId());
  if(applications.existsByApplicantEmailIgnoreCaseAndProgramId(r.applicant().email(),program.getId()))throw new ConflictException("An application already exists for this email and program");
  EligibilityDecision decision=eligibility.evaluate(r.applicant(),r.category());
  Applicant applicant=applicants.resolveForApplication(r.applicant(),decision.category());
  RecruitmentApplication app=new RecruitmentApplication(); app.setApplicant(applicant);app.setProgram(program);app.setCategory(decision.category());app.setEligibilityStatus(decision.status());app.setStatus(ApplicationStatus.SUBMITTED);app.setTermsAccepted(true);
  applications.saveAndFlush(app);app.setApplicationNumber(numbers.generate(app.getId()));applications.saveAndFlush(app);
  ApplicationPayment payment=new ApplicationPayment();payment.setApplication(app);payment.setAmount(APPLICATION_FEE);payment.setStatus(PaymentStatus.PENDING);payments.saveAndFlush(payment);
  log.info("Recruitment application submitted: {}",app.getApplicationNumber());return response(app,payment);
 }
 @Transactional(readOnly=true) public ApplicationResponse get(String number){RecruitmentApplication a=find(number);return response(a,payment(number));}
 @Transactional(readOnly=true) public ApplicationResponse get(Long id){RecruitmentApplication a=applications.findById(id).orElseThrow(()->new ResourceNotFoundException("Application not found: "+id));return response(a,payment(a.getApplicationNumber()));}
 @Transactional(readOnly=true) public ApplicationStatusResponse status(String number){RecruitmentApplication a=find(number);return new ApplicationStatusResponse(number,a.getStatus(),payment(number).getStatus());}
 @Transactional(readOnly=true) public EligibilityResponse checkEligibility(EligibilityCheckRequest r){activeProgram(r.programId());EligibilityDecision d=eligibility.evaluate(r.applicant(),r.category());return new EligibilityResponse(d.category(),d.status(),d.message());}
 @Transactional public ApplicationResponse update(String number,ApplicationUpdateRequest r){RecruitmentApplication a=find(number);if(a.getStatus()!=ApplicationStatus.SUBMITTED)throw new BusinessValidationException("Only SUBMITTED applications can be updated");if(r.applicant()!=null)applicants.apply(a.getApplicant(),r.applicant());if(r.programId()!=null)a.setProgram(activeProgram(r.programId()));if(r.category()!=null){EligibilityDecision d=eligibility.evaluate(r.applicant()!=null?r.applicant():snapshot(a.getApplicant()),r.category());a.setCategory(d.category());a.setEligibilityStatus(d.status());}applications.saveAndFlush(a);log.info("Recruitment application updated: {}",number);return response(a,payment(number));}
 RecruitmentApplication find(String number){return applications.findByApplicationNumber(number).orElseThrow(()->new ResourceNotFoundException("Application not found: "+number));}
 ApplicationPayment payment(String number){return payments.findByApplicationApplicationNumber(number).orElseThrow(()->new ResourceNotFoundException("Payment status not found for application: "+number));}
 private Program activeProgram(Long id){Program p=programs.findById(id).orElseThrow(()->new ResourceNotFoundException("Program not found: "+id));if(!p.isActive())throw new BusinessValidationException("Program is not active: "+id);return p;}
 private ApplicantRequest snapshot(Applicant a){return new ApplicantRequest(a.getName(),a.getEmail(),a.getPhone(),a.getQualification(),a.getPercentage(),a.getExperienceMonths(),a.getCollegeName(),a.getDepartment(),a.getCategory());}
 ApplicationResponse response(RecruitmentApplication a,ApplicationPayment p){return new ApplicationResponse(a.getId(),a.getApplicationNumber(),applicants.toResponse(a.getApplicant()),new ReferenceResponse(a.getProgram().getId(),a.getProgram().getCode(),a.getProgram().getName()),a.getCategory(),a.getEligibilityStatus(),a.getStatus(),p.getStatus(),p.getAmount(),a.getCreatedAt(),a.getUpdatedAt());}
}
