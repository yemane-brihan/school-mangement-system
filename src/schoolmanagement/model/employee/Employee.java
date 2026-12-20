package schoolmanagement.model.employee;

import schoolmanagement.model.person.Person;

public class Employee {
    private double salary;
    private Person person;
    

    public Employee(Person person, double salary) {
        this.person = person;
        this.salary = salary;

    }

    public Person getPerson() {
        return person;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return person + "salary" + salary;
    }

}
