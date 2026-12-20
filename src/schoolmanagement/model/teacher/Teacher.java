package schoolmanagement.model.teacher;

import schoolmanagement.model.person.Person;
import java.math.BigDecimal;
import schoolmanagement.model.employee.Employee;
import schoolmanagement.model.employee.EmployementStatus;
import schoolmanagement.model.employee.EmploymentType;

public class Teacher extends Employee {

    private String qualification;

    public Teacher(Person person, BigDecimal salary, EmployementStatus employementStatus,
            EmploymentType employmentType, String qualification) {
        super(person, salary, employementStatus, employmentType);
        this.qualification = qualification;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    @Override
    public String toString() {
        return super.toString() + "Qualification" + qualification;
    }

}
