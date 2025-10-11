package SOAP.db.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Employee {
    private Long employee_id;
    private String name;
    private String department;
    private String phone;
    private String address;
    private BigDecimal salary;
    private String email;
    private LocalDate birth_date;
}