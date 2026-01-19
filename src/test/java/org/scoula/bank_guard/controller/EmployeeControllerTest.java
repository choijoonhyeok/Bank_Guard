//package org.scoula.bank_guard.controller;
//
//import org.junit.jupiter.api.Test;
//import org.scoula.bank_guard.domain.employee.Employee;
//import org.scoula.bank_guard.domain.employee.EmployeeService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.junit.jupiter.api.Assertions.*;
//@WebMvcTest(EmployeeController.class)
//class EmployeeControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private EmployeeService employeeService;
//
//    @Test
//    void getEmployee_success() throws Exception {
//        Employee emp = new Employee();
//        emp.setId(1L);
//        emp.setName("홍길동");
//
//        given(employeeService.findById(1L)).willReturn(emp);
//
//        mockMvc.perform(get("/employees/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("홍길동"));
//    }
//
////    @Test
//    void findAll() {
//    }
//
//    @Test
//    void findById() {
//    }
//
//    @Test
//    void update() {
//    }
//
//    @Test
//    void suspend() {
//    }
//
//    @Test
//    void delete() {
//    }
}