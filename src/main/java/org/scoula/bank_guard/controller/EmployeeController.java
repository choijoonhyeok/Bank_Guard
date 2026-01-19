package org.scoula.bank_guard.controller;

import lombok.RequiredArgsConstructor;
import org.scoula.bank_guard.domain.employee.Employee;
import org.scoula.bank_guard.domain.employee.EmployeeDTO;
import org.scoula.bank_guard.domain.employee.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    //생성
    //@RequestBody : HTTP 요청 Body (JSON) => 객체 데이터 전달 (등록/수정)
    @PostMapping
    public EmployeeDTO create(@RequestBody EmployeeDTO employee){
        return employeeService.create(employee);
    }

    //전체조회
    @GetMapping
    public List<EmployeeDTO> findAll(){
        return employeeService.findAll();
    }

    //단건조회
    //@PathVariable :URL 경로 값	 => 특정 리소스 식별 (조회/삭제)
    @GetMapping("/{id}")
    public EmployeeDTO findById(@PathVariable Long id){
        return employeeService.findById(id);
    }

    //수정
    //@RequestParam : 쿼리 파라미터
    @PutMapping("/{id}")
    public EmployeeDTO update(
            @PathVariable Long id,
            @RequestParam String department,
            @RequestParam String position
    ) {
        return employeeService.update(id, department, position);
    }

    //비활성화
    @PatchMapping("/{id}/suspend")
    public void suspend(@PathVariable Long id){
        employeeService.suspend(id);
    }

    //삭제
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        employeeService.delete(id);
    }

}
