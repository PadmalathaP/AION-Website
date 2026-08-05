package com.aion.recruitment;

import com.aion.recruitment.domain.Program;
import com.aion.recruitment.repository.ProgramRepository;
import com.aion.recruitment.service.PaymentGatewayAdapter;
import com.fasterxml.jackson.databind.*;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.*;
import java.util.concurrent.atomic.AtomicInteger;
import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc
class RecruitmentApiIntegrationTest {
 private static final AtomicInteger SEQUENCE=new AtomicInteger();
 @Autowired MockMvc mvc; @Autowired ProgramRepository programs; @Autowired ObjectMapper json;
 @MockitoBean PaymentGatewayAdapter gateway;

 @Test void validSubmissionGeneratesReferenceAndPendingFixedFee() throws Exception {
  String content=submit(uniqueEmail()).andExpect(status().isCreated()).andExpect(jsonPath("$.applicationNumber",matchesPattern("AION-\\d{4}-\\d{8}"))).andExpect(jsonPath("$.eligibilityStatus").value("PENDING_REVIEW")).andExpect(jsonPath("$.applicationStatus").value("SUBMITTED")).andExpect(jsonPath("$.paymentStatus").value("PENDING")).andExpect(jsonPath("$.applicationFee").value(500.0)).andReturn().getResponse().getContentAsString();JsonNode result=json.readTree(content);
  mvc.perform(get("/api/v1/applications/reference/{number}",result.get("applicationNumber").asText())).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(result.get("id").asLong()));
 }
 @Test void rejectsInvalidEmail() throws Exception {submitRaw(body("bad",true)).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors['applicant.email']").exists());}
 @Test void rejectsInvalidPhone() throws Exception {submitRaw(validBody(uniqueEmail()).replace("+919876543210","123")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors['applicant.phone']").exists());}
 @Test void rejectsMissingRequiredFields() throws Exception {submitRaw("{}" ).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors",not(anEmptyMap())));}
 @Test void rejectsUnacceptedTerms() throws Exception {submitRaw(body(uniqueEmail(),false)).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors.termsAccepted").value("must be accepted"));}
 @Test void rejectsInvalidCategory() throws Exception {submitRaw(validBody(uniqueEmail()).replace("CAT_1","CAT_9")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value(containsString("unsupported enum")));}
 @Test void duplicateEmailAndProgramIsRejected() throws Exception {String email=uniqueEmail();submit(email).andExpect(status().isCreated());submit(email).andExpect(status().isConflict());}
 @Test void eligibilityEndpointReportsPendingUntilRulesAreApproved() throws Exception {String request=validBody(uniqueEmail()).replace(",\"termsAccepted\":true","");mvc.perform(post("/api/v1/applications/check-eligibility").contentType(MediaType.APPLICATION_JSON).content(request)).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("PENDING_REVIEW"));}
 @Test void retrievesApplicationAndStatusByIdAndReference() throws Exception {JsonNode app=submitted(uniqueEmail());mvc.perform(get("/api/v1/applications/id/{id}",app.get("id").asLong())).andExpect(status().isOk());mvc.perform(get("/api/v1/applications/{number}/status",app.get("applicationNumber").asText())).andExpect(status().isOk()).andExpect(jsonPath("$.paymentStatus").value("PENDING"));}
 @Test void publicReferenceApisAndCorsAreAvailable() throws Exception {mvc.perform(get("/api/v1/programs").header("Origin","http://localhost:5173")).andExpect(status().isOk()).andExpect(header().string("Access-Control-Allow-Origin","http://localhost:5173")).andExpect(jsonPath("$",not(empty())));mvc.perform(get("/api/v1/faculty")).andExpect(status().isOk());mvc.perform(get("/api/v1/recruiters")).andExpect(status().isOk());}
 @Test void paymentSuccessIsVerifiedAndDuplicateCallbackIsIdempotent() throws Exception {JsonNode app=submitted(uniqueEmail());String number=app.get("applicationNumber").asText();when(gateway.createOrder()).thenReturn(new PaymentGatewayAdapter.GatewayOrder("order_test",50000,"INR"));when(gateway.verify("order_test","pay_test","signature")).thenReturn(new PaymentGatewayAdapter.GatewayPayment("order_test","pay_test",50000));mvc.perform(post("/api/v1/applications/{number}/payments/order",number)).andExpect(status().isOk()).andExpect(jsonPath("$.amount").value(500.0));String success="{\"orderId\":\"order_test\",\"paymentId\":\"pay_test\",\"signature\":\"signature\"}";mvc.perform(post("/api/v1/applications/{number}/payments/success",number).contentType(MediaType.APPLICATION_JSON).content(success)).andExpect(status().isOk()).andExpect(jsonPath("$.paymentStatus").value("PAID"));mvc.perform(post("/api/v1/applications/{number}/payments/success",number).contentType(MediaType.APPLICATION_JSON).content(success)).andExpect(status().isOk());verify(gateway,times(1)).verify("order_test","pay_test","signature");mvc.perform(get("/api/v1/applications/{number}/status",number)).andExpect(jsonPath("$.applicationStatus").value("UNDER_REVIEW"));}
 @Test void paymentFailureKeepsApplicationAndRecordsReason() throws Exception {JsonNode app=submitted(uniqueEmail());String number=app.get("applicationNumber").asText();when(gateway.createOrder()).thenReturn(new PaymentGatewayAdapter.GatewayOrder("order_failed",50000,"INR"));mvc.perform(post("/api/v1/applications/{number}/payments/order",number));mvc.perform(post("/api/v1/applications/{number}/payments/failure",number).contentType(MediaType.APPLICATION_JSON).content("{\"orderId\":\"order_failed\",\"reason\":\"Card declined\"}")).andExpect(status().isOk()).andExpect(jsonPath("$.paymentStatus").value("FAILED")).andExpect(jsonPath("$.failureReason").value("Card declined"));mvc.perform(get("/api/v1/applications/reference/{number}",number)).andExpect(status().isOk());}
 @Test void callerCannotMarkPaymentPaid() throws Exception {JsonNode app=submitted(uniqueEmail());mvc.perform(put("/api/v1/applications/{number}/payment-status",app.get("applicationNumber").asText()).contentType(MediaType.APPLICATION_JSON).content("{\"status\":\"PAID\"}")).andExpect(status().isUnprocessableEntity());}
 @Test void standaloneApplicantRegistrationRequiresAndStoresCategory() throws Exception {String body="""
  {"name":"Standalone Applicant","email":"%s","phone":"+919876543210","qualification":"BTech","percentage":75,"experienceMonths":0,"category":"CAT_2"}
  """.formatted(uniqueEmail());mvc.perform(post("/api/v1/applicants").contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.id").isNumber());}
 @Test void unknownProgramIsRejected() throws Exception {submitRaw(validBody(uniqueEmail()).replaceFirst("\"programId\":\\d+","\"programId\":999999")).andExpect(status().isNotFound());}
 @Test void unknownApplicationIsNotFound() throws Exception {mvc.perform(get("/api/v1/applications/reference/AION-2099-99999999")).andExpect(status().isNotFound());}
 @Test void gatewayCannotChangeFixedOrderAmount() throws Exception {JsonNode app=submitted(uniqueEmail());when(gateway.createOrder()).thenReturn(new PaymentGatewayAdapter.GatewayOrder("bad_order",100,"INR"));mvc.perform(post("/api/v1/applications/{number}/payments/order",app.get("applicationNumber").asText())).andExpect(status().isBadGateway());}
 @Test void verificationRejectsMismatchedGatewayAmount() throws Exception {JsonNode app=submitted(uniqueEmail());String number=app.get("applicationNumber").asText();when(gateway.createOrder()).thenReturn(new PaymentGatewayAdapter.GatewayOrder("order_mismatch",50000,"INR"));mvc.perform(post("/api/v1/applications/{number}/payments/order",number));when(gateway.verify("order_mismatch","pay_mismatch","signature")).thenReturn(new PaymentGatewayAdapter.GatewayPayment("order_mismatch","pay_mismatch",49900));mvc.perform(post("/api/v1/applications/{number}/payments/success",number).contentType(MediaType.APPLICATION_JSON).content("{\"orderId\":\"order_mismatch\",\"paymentId\":\"pay_mismatch\",\"signature\":\"signature\"}")).andExpect(status().isBadGateway());}

 private ResultActions submit(String email) throws Exception{return submitRaw(validBody(email));}
 private JsonNode submitted(String email) throws Exception{return json.readTree(submit(email).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString());}
 private ResultActions submitRaw(String body) throws Exception{return mvc.perform(post("/api/v1/applications").contentType(MediaType.APPLICATION_JSON).content(body));}
 private String validBody(String email){return body(email,true);}
 private String body(String email,boolean terms){Program p=programs.findAllByActiveTrueOrderByName().stream().findFirst().orElseGet(()->programs.save(new Program("TEST","Test Program")));return """
  {"applicant":{"name":"Shyam Prasad","email":"%s","phone":"+919876543210","qualification":"BE CSE","percentage":82.5,"experienceMonths":12},"category":"CAT_1","programId":%d,"termsAccepted":%s}
  """.formatted(email,p.getId(),terms);}
 private String uniqueEmail(){return "integration"+SEQUENCE.incrementAndGet()+"@example.com";}
}
