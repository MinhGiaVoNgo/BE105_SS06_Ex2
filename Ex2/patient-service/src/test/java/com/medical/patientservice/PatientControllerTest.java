package com.medical.patientservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medical.patientservice.entity.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createAndGetPatientSuccessfully() throws Exception {
        Patient patient = new Patient(
                null,
                "Nguyen Van A",
                LocalDate.of(1995, 5, 20),
                "Male",
                "0901234567",
                "123 Le Loi, TP.HCM",
                "Di ung khang sinh Penicillin"
        );

        String response = mockMvc.perform(post("/api/v1/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patient)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.fullName").value("Nguyen Van A"))
                .andExpect(jsonPath("$.address").value("123 Le Loi, TP.HCM"))
                .andExpect(jsonPath("$.medicalHistory").value("Di ung khang sinh Penicillin"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Patient created = objectMapper.readValue(response, Patient.class);

        mockMvc.perform(get("/api/v1/patients/{id}", created.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Nguyen Van A"));
    }
}
