package org.scoula.bank_guard.domain.employee;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="EMPLOYEE")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder

public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long employeeId;

    @Column(nullable = false, unique = true)
    private String empNo;   // 사번

    @Column(nullable = false)
    private String name;

    private String department;

    private String position;

    @Column(nullable = false)
    private String status; //ACTIVE/SUSPENDED

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
        if(this.status == null){
            this.status = "ACTIVE";
        }
    }
    public void suspend(){
        if("RESIGNED".equals(this.status)){
            throw new IllegalStateException("퇴사자는 정지 불가");
        }
        this.status = "SUSPENDED";
    }

    public void changeDepartment(String department) {
        this.department = department;
    }

    public void changePosition(String position) {
        this.position = position;
    }
}
