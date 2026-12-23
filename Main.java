
import schoolmanagement.model.course.Course;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.person.Person;

import schoolmanagement.model.student.Student;
import schoolmanagement.model.teacher.Teacher;

public class Main {
   public static void main(String[] args) {

      Person person = new Person("Yemane", 12, null, null, null, null);
      Person personTeacher = new Person("Teacher Abebe", 12, null, null, null, null);

      Student student = new Student(person, 120);
      Teacher teacher = new Teacher(personTeacher, null, null, null, null);

      Course course = new Course(12, "JAva", teacher);
      Enrolement enrolement = new Enrolement(null, course);
      enrolement.setGrade(57.0);

      System.out.println(enrolement.toString());
      course.displayEnrolements();

      System.out.println(enrolement.getStudent());
      System.out.println(enrolement.getCourse());
      Course java01 = new Course(0, "Java01", teacher);
      Enrolement enrolement2 = new Enrolement(student, java01);
      System.out.println("++++++++++++++++++");
      try {
         enrolement2.setGrade(781.0);
         System.out.println("Accepted" + enrolement2.getGrade());
         enrolement2.setGrade(null);
         System.out.println("never printed");
      } catch (IllegalArgumentException e) {
         System.out.println(e.getMessage());
      }
      System.out.println(enrolement2.getGrade());

      System.out.println("==================");
      System.out.println(student.calculateGrade());

      System.out.println(course.getTeacher().getPerson().getName());
      for (Enrolement e : student.getEnrolements()) {

         System.out.println(e.getCourse().getTitel() + "- ->" + e.getGrade());

         for (Course t : teacher.getCourese()) {
            System.out.println(t.getTitel());

         }
      }

   }
}
