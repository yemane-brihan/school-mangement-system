package schoolmanagement.model.teacher;

import schoolmanagement.model.person.Person;
import java.math.BigDecimal;
import java.util.ArrayList;

import schoolmanagement.model.course.Course;
import schoolmanagement.model.employee.Employee;
import schoolmanagement.model.employee.EmployementStatus;
import schoolmanagement.model.employee.EmploymentType;

public class Teacher extends Employee {
    private String qualification;
    private ArrayList<Course> courses = new ArrayList<>();

    public Teacher(Person person, BigDecimal salary, EmployementStatus employementStatus,
            EmploymentType employmentType, String qualification) {
        super(person, salary, employementStatus, employmentType);
        this.qualification = qualification;
    }

    public void addToCourse(Course course) {
        courses.add(course);
    }

    public void removeFromeCourse(Course course) {
        courses.remove(course);
    }

    public ArrayList<Course> getCourese() {
        return courses;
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
