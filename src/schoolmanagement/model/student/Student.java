package schoolmanagement.model.student;
import java.util.ArrayList;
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

    public void addToEnrolments(Enrolement enrolement){
        enrolements.add(enrolement);
    }

    public void calculateGrade(){
      
    }

    public  ArrayList<Enrolement> getEnrolements(){
        return  enrolements;
    }

  @Override
  public String toString(){
  return person + " Studnet id " + studentId;
  }
}