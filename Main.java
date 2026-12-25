
import schoolmanagement.model.course.Course;
import schoolmanagement.model.enrolment.Enrolement;
//import schoolmanagement.model.person.Person;
import schoolmanagement.model.semister.Semister;
import schoolmanagement.model.student.Student;
//import schoolmanagement.model.teacher.Teacher;

public class Main {
   public static void main(String[] args) {
      // Teacher teacher =new Teacher(null, null, null, null, null);
      // Course java = new Course(0, null);
      // Student student = new Student(null, 23);
      // try{
      //    Enrolement enrolement = new Enrolement(null, null);
      // }
      // catch(IllegalArgumentException ex){
      //   System.out.println("Coun not create enrolmnt: " + ex.getMessage());
      // }

      Student sara =new Student(null, 01);
      Student dawit = new Student(null, 02);
      Course math = new Course(1, "Math");
      Course physics =new Course(02, "Physics");

      // new Enrolement(sara, math).setGrade(78.0);;
      Semister firstSemister = new Semister();
      Enrolement saraMath = new Enrolement(dawit, math,firstSemister);
      saraMath.setGrade(90.0);
      Enrolement saraPh = new Enrolement(dawit, physics,firstSemister);
      saraPh.setGrade( 60.0);
      System.out.println(saraPh.getGrade());
      System.out.println(saraMath.getCourse().getTitel()+saraMath.getGrade());

     System.out.println( dawit.calculateGrade());
   


      try{
         new Enrolement(sara, math,firstSemister);
      }catch(IllegalStateException ex){
         System.out.println("Refused:" + ex.getMessage());
      }
      System.out.println(sara.getEnrolements().size());
      new Enrolement(sara, physics,firstSemister);
  
      System.out.println(sara.getEnrolements().size());
      System.out.println(dawit.getEnrolements().size());
     

   }
}