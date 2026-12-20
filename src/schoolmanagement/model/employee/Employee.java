package schoolmanagement.model.employee;

import java.math.BigDecimal;

import schoolmanagement.model.person.Person;

public abstract class Employee {
    private BigDecimal salary;
    private Person person;
    private EmployementStatus employementStatus;
    private EmploymentType employmentType;

    public Employee(Person person, BigDecimal salary, EmployementStatus employementStatus,
            EmploymentType employmentType) {
        this.person = person;
        this.salary = salary;
        this.employementStatus = employementStatus;
        this.employmentType = employmentType;

    }

    public EmployementStatus getEmployementStatus() {
        return employementStatus;
    }

    public EmploymentType getEmploymentType() {
        return employmentType;
    }

    public Person getPerson() {
        return person;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setEmploymentType(EmploymentType employmentType) {
        this.employmentType = employmentType;
    }

    public void setEmployementStatus(EmployementStatus employementStatus) {
        this.employementStatus = employementStatus;

    }

    @Override
    public String toString() {
        return person + "salary" + salary + "Employee status:" + employementStatus + "Emplyemnt type: "
                + employmentType;
    }

}
