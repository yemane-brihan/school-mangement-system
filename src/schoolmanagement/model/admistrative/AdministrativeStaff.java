package schoolmanagement.model.admistrative;

import java.math.BigDecimal;

import schoolmanagement.model.employee.Employee;
import schoolmanagement.model.employee.EmployementStatus;
import schoolmanagement.model.employee.EmploymentType;
import schoolmanagement.model.person.Person;

public class AdministrativeStaff extends Employee {
    private String departement;
    public AdministrativeStaff(Person person, BigDecimal salary, EmployementStatus employementStatus,
            EmploymentType employmentType,String department) {
        super(person, salary, employementStatus, employmentType);
  this.departement =department;

    }

    public void setDepatement(String department){
        this.departement  =department;

    }

    public String getDepartment(){
        return  departement;
    }
 @Override
    public String toString(){
        return  super.toString() + "Departement "+departement;
    }
}
