package com.employee.system;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GeneratedMockMvcFunctionalTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void testget() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapiattendance() throws Exception {
        mockMvc.perform(post("/api/attendance/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendanceid() throws Exception {
        mockMvc.perform(get("/api/attendance/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendanceemployeeemployeeiddate() throws Exception {
        mockMvc.perform(get("/api/attendance/employee/{employeeId}/date")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendanceemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/attendance/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendanceemployeeemployeeidrange() throws Exception {
        mockMvc.perform(get("/api/attendance/employee/{employeeId}/range")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendancerange() throws Exception {
        mockMvc.perform(get("/api/attendance/range")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputapiattendanceid() throws Exception {
        mockMvc.perform(get("/api/attendance/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeleteapiattendanceid() throws Exception {
        mockMvc.perform(get("/api/attendance/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiattendanceemployeeemployeeidsummary() throws Exception {
        mockMvc.perform(get("/api/attendance/employee/{employeeId}/summary")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapidocuments() throws Exception {
        mockMvc.perform(post("/api/documents/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapidocumentsemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/documents/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapidocumentsdownloadid() throws Exception {
        mockMvc.perform(get("/api/documents/download/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeleteapidocumentsid() throws Exception {
        mockMvc.perform(get("/api/documents/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapiemployees() throws Exception {
        mockMvc.perform(post("/api/employees/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeesid() throws Exception {
        mockMvc.perform(get("/api/employees/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeesempemployeeid() throws Exception {
        mockMvc.perform(get("/api/employees/emp/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployees() throws Exception {
        mockMvc.perform(get("/api/employees/")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeesdepartmentdepartment() throws Exception {
        mockMvc.perform(get("/api/employees/department/{department}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeesdesignationdesignation() throws Exception {
        mockMvc.perform(get("/api/employees/designation/{designation}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeessearch() throws Exception {
        mockMvc.perform(get("/api/employees/search")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputapiemployeesid() throws Exception {
        mockMvc.perform(get("/api/employees/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpatchapiemployeesidstatus() throws Exception {
        mockMvc.perform(get("/api/employees/{id}/status")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeleteapiemployeesid() throws Exception {
        mockMvc.perform(get("/api/employees/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiemployeesstatsactivecount() throws Exception {
        mockMvc.perform(get("/api/employees/stats/active-count")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapikpis() throws Exception {
        mockMvc.perform(post("/api/kpis/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapikpisid() throws Exception {
        mockMvc.perform(get("/api/kpis/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapikpisemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/kpis/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapikpisactive() throws Exception {
        mockMvc.perform(get("/api/kpis/active")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapikpisfrequencyfrequency() throws Exception {
        mockMvc.perform(get("/api/kpis/frequency/{frequency}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputapikpisid() throws Exception {
        mockMvc.perform(get("/api/kpis/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpatchapikpisidprogress() throws Exception {
        mockMvc.perform(get("/api/kpis/{id}/progress")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeleteapikpisid() throws Exception {
        mockMvc.perform(get("/api/kpis/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapileaves() throws Exception {
        mockMvc.perform(post("/api/leaves/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputapileavesidapprove() throws Exception {
        mockMvc.perform(get("/api/leaves/{id}/approve")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapileavesemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/leaves/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapileavesstatusstatus() throws Exception {
        mockMvc.perform(get("/api/leaves/status/{status}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapileavesid() throws Exception {
        mockMvc.perform(get("/api/leaves/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapileavesemployeeemployeeidbalanceyear() throws Exception {
        mockMvc.perform(get("/api/leaves/employee/{employeeId}/balance/{year}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapimanagerfeedback() throws Exception {
        mockMvc.perform(post("/api/manager-feedback/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapimanagerfeedbackid() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapimanagerfeedbackemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapimanagerfeedbackmanagermanagerid() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/manager/{managerId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapimanagerfeedbacktypetype() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/type/{type}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapimanagerfeedbackemployeeemployeeidcategorycategory() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/employee/{employeeId}/category/{category}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testputapimanagerfeedbackid() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testdeleteapimanagerfeedbackid() throws Exception {
        mockMvc.perform(get("/api/manager-feedback/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostapiperformancegoals() throws Exception {
        mockMvc.perform(post("/api/performance-goals/")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiperformancegoalsid() throws Exception {
        mockMvc.perform(get("/api/performance-goals/{id}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiperformancegoalsemployeeemployeeid() throws Exception {
        mockMvc.perform(get("/api/performance-goals/employee/{employeeId}")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testgetapiperformancegoals() throws Exception {
        mockMvc.perform(get("/api/performance-goals/")).andExpect(status().is2xxSuccessful());
    }
}
