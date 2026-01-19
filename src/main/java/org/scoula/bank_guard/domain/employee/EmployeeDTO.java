package org.scoula.bank_guard.domain.employee;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDTO {

    private Long employeeId;
    private String empNo;
    private String name;
    private String department;
    private String position;
    private String status;

}
