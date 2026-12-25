package schoolmanagement.model.student;

import java.util.ArrayList;

import schoolmanagement.model.course.Course;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.person.Person;

public class Student {
    private Person person;

    private int studentId;
    private ArrayList<Enrolement> enrolements = new ArrayList<>();

    public Student(Person person, int studentId) {
        this.person = person;
        this.studentId = studentId;
    }

    public Person getPerson() {
        return person;

    }

    public void addToEnrolments(Enrolement enrolement) {
        enrolements.add(enrolement);
    }

    public boolean isEnrolledIn(Course course){
        for(Enrolement e:enrolements){
            if(e.getCourse().getCourseId()==course.getCourseId()){
                return  true;
            }
        }
        return  false;
    }

    public Double calculateGrade() {
        int count = 0;
        Double calculateGrade = 0.0;
        for (Enrolement e : enrolements) {

            if (e.getGrade() == null) {
             return  null;

            }

            else {
                count++;
                calculateGrade += e.getGrade();
            }
        }
        return calculateGrade = calculateGrade / count;

    }

    public ArrayList<Enrolement> getEnrolements() {
        return enrolements;
    }

    @Override
    public String toString() {
        return person + " Studnet id " + studentId;
    }
}