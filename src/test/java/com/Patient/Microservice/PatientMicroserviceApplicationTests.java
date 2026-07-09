package com.Patient.Microservice;

import com.Patient.Microservice.pmcmodel.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PatientMicroserviceApplicationTests {

	@Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllPatients() throws Exception {
        mockMvc.perform(get("/patients"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetPatientById() throws Exception {
        // Assume a patient with id "1" exists
        mockMvc.perform(get("/patients/1"))
                .andExpect(status().isOk());
    }

    @Test
    public void testAddPatient() throws Exception {
        Patient patient = new Patient();
        patient.setFirstName("John");
        patient.setLastName("Doe");
        patient.setDateOfBirth(new Date());
        patient.setContactNumber("1234567890");
        patient.setEmailAddress("john.doe@example.com");
        patient.setGender("Male");

        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(patient);

        mockMvc.perform(post("/patients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());
    }

    @Test
    public void testUpdatePatient() throws Exception {
        // Assume a patient with id "1" exists
        Patient patient = new Patient();
        patient.setFirstName("Jane");
        patient.setLastName("Doe");
        patient.setDateOfBirth(new Date());
        patient.setContactNumber("0987654321");
        patient.setEmailAddress("jane.doe@example.com");
        patient.setGender("Female");

        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(patient);

        mockMvc.perform(put("/patients/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());
    }

    @Test
    public void testDeletePatient() throws Exception {
        // Assume a patient with id "1" exists
        mockMvc.perform(delete("/patients/1"))
                .andExpect(status().isOk());
    }
}