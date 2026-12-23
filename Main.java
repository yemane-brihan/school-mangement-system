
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
      Enrolement enrolement = new Enrolement(student, course);

      System.out.println(enrolement.toString());
      course.displayEnrolements();

      System.out.println(enrolement.getStudent());
      System.out.println(enrolement.getCourse());
      Course java01 = new Course(0, "Java01", teacher);


      System.out.println(course.getTeacher().getPerson().getName());
      for (Enrolement e : student.getEnrolements()) {

         System.out.println(e.getCourse().getTitel() + "- ->" + e.getGrade());

         for (Course t : teacher.getCourese()) {
            System.out.println(t.getTitel());

         }
      }

   }
}
