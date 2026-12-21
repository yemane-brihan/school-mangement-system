package schoolmanagement.model.enrolment;

import schoolmanagement.model.course.Course;
import schoolmanagement.model.semister.Semister;
import schoolmanagement.model.student.Student;

public class Enrolement {
    private Student student;
    private Course course;
    private Semister semister;
    private Double grade;

    public Enrolement(Student student, Course course, Semister semister) {
        this.student = student;
        this.semister = semister;
        this.course = course;
        grade=null;//Starts ungraded until setGrade() is called
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
 
  public String formatGrade(){
    return grade==null?"Not graded":String.valueOf(grade);
  }


}
