
import schoolmanagement.model.course.Course;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.person.Person;

import schoolmanagement.model.student.Student;
import schoolmanagement.model.teacher.Teacher;

public class Main {
   public static void main(String[] args) {
      Teacher teacher =new Teacher(null, null, null, null, null);
      Course java = new Course(0, null);
      Student student = new Student(null, 23);
      try{
         Enrolement enrolement = new Enrolement(null, null);
      }
      catch(NullPointerException |IllegalArgumentException ex){
        System.out.println("Coun not create enrolmnt: " + ex.getMessage());
      }

   }
}