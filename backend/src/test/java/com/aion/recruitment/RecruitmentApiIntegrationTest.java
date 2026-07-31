package com.aion.recruitment;

import com.aion.recruitment.domain.Program;
import com.aion.recruitment.repository.ProgramRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc
class RecruitmentApiIntegrationTest {
 @Autowired MockMvc mvc; @Autowired ProgramRepository programs;
 @Test void submitsAndRetrievesApplicationWithPendingPayment() throws Exception {
  Program p=programs.findAllByActiveTrueOrderByName().stream().findFirst().orElseGet(()->programs.save(new Program("TEST","Test Program")));
  String body="""
   {"applicant":{"name":"Shyam Prasad","email":"integration@example.com","phone":"+919876543210","qualification":"BE CSE","percentage":82.5,"experienceMonths":12},"category":"CAT_1","programId":%d,"termsAccepted":true}
   """.formatted(p.getId());
  String response=mvc.perform(post("/api/v1/applications").contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.applicationNumber",matchesPattern("AION-\\d{4}-\\d{8}"))).andExpect(jsonPath("$.applicationStatus").value("SUBMITTED")).andExpect(jsonPath("$.paymentStatus").value("PENDING")).andReturn().getResponse().getContentAsString();
  String number=response.substring(response.indexOf("AION-"),response.indexOf("AION-")+18);
  mvc.perform(get("/api/v1/applications/{number}/status",number)).andExpect(status().isOk()).andExpect(jsonPath("$.paymentStatus").value("PENDING"));
 }
 @Test void rejectsInvalidApplicationWithFieldErrors() throws Exception {
  mvc.perform(post("/api/v1/applications").contentType(MediaType.APPLICATION_JSON).content("""
   {"applicant":{"name":"","email":"bad","phone":"1","qualification":"","percentage":101,"experienceMonths":-1},"category":"CAT_1","programId":1,"termsAccepted":false}
   """)).andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Validation failed")).andExpect(jsonPath("$.fieldErrors",aMapWithSize(greaterThan(0))));
 }
}
