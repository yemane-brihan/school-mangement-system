import schoolmanagement.model.person.Person;
import schoolmanagement.model.person.PersonalStatus;
import schoolmanagement.model.student.Student;

public class Main {
 public static void main(String[] args) {
    Person person = new Person("Abebe", 23, "Addis", "0940973097", "Yemane@gmail.com",PersonalStatus.ACTIVE);
Student student = new Student(person, 56, 90);
System.out.println(student);
 }   
}
