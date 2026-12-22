import schoolmanagement.model.course.Course;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.person.Person;
import schoolmanagement.model.person.PersonalStatus;
import schoolmanagement.model.student.Student;
import schoolmanagement.model.teacher.Teacher;

public class Main {
   public static void main(String[] args) {
      Person person = new Person("Yemane", 12, null, null, null, null);
      Student student = new Student(person, 120);

      Course course = new Course(12, "JAva");
      Enrolement enrolement = new Enrolement(student, course);
      System.out.println(enrolement.toString());
     course.displayEnrolements();
     System.out.println(enrolement.getStudent());
     System.out.println(enrolement.getCourse());

     for(Enrolement e:student.getEnrolements()){
         System.out.println(e.getCourse().getTitel()+"- ->" + e.getGrade());
     }


   }
}
