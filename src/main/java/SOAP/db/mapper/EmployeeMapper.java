package SOAP.db.mapper;

import SOAP.db.model.Employee;
import org.apache.ibatis.annotations.*;

@Mapper
public interface EmployeeMapper {

    @Insert("INSERT INTO employee (employee_id, name, department, phone, address, salary, email, birth_date) VALUES (#{employee_id}, #{name}, #{department}, #{phone}, #{address}, #{salary}, #{email}, #{birth_date})")
    void insertEmployee(Employee employee);

    @Select("SELECT * FROM employee WHERE employee_id = #{id}")
    Employee getEmployeeById(@Param("id") Long id);

    @Select("SELECT TOP(1) * FROM users WHERE email = #{email}")
    Employee getUserById(@Param("email") String email);


    @Update("UPDATE employee SET " +
            "name = #{name}, " +
            "address = #{address}, " +
            "department = #{department}, " +
            "phone = #{phone}, " +
            "email = #{email}, " +
            "salary = #{salary}, " +
            "birth_date = #{birth_date} " +
            "WHERE employee_id = #{employee_id}")
    int updateEmployeeById(Employee employee);


}



