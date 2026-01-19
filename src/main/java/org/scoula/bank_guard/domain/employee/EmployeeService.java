package org.scoula.bank_guard.domain.employee;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional // 성공하면 전부 반영(commit), 중간에 에러나면 전부취소(Rollback)

public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    //생성
    public EmployeeDTO create(EmployeeDTO dto) {
        Employee employee = toEntity(dto);
        Employee saved = employeeRepository.save(employee);
        return toDTO(saved);
    }

    //전체조회
    @Transactional(readOnly = true)
    public List<EmployeeDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    //단건조회
    @Transactional(readOnly = true)
    public EmployeeDTO findById(Long id) {
        return toDTO(employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사원 없음")));
    }

    //수정
    public EmployeeDTO  update(Long id, String department, String position) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사원 없음"));
        employee.changeDepartment(department);
        employee.changePosition(position);

        return toDTO(employee);
    }


    //비활성화
    public void suspend(Long id) {
        findEntity(id).suspend();
    }


    //삭제
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    //======= 변환 메서드=================
    private EmployeeDTO toDTO(Employee e) {
        return new EmployeeDTO(
                e.getEmployeeId(),
                e.getEmpNo(),
                e.getName(),
                e.getDepartment(),
                e.getPosition(),
                e.getStatus()
        );
    }
    private Employee toEntity(EmployeeDTO dto) {
        return Employee.builder()
                .empNo(dto.getEmpNo())
                .name(dto.getName())
                .department(dto.getDepartment())
                .position(dto.getPosition())
                .build();
    }

    private Employee findEntity(Long id) {
        return employeeRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사원 없음"));
    }

}
