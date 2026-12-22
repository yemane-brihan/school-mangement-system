package schoolmanagement.model.enrolment;

import schoolmanagement.model.course.Course;
import schoolmanagement.model.semister.Semister;
import schoolmanagement.model.student.Student;

public class Enrolement {
  private Student student;
  private Course course;
  private Semister semister;
  private Double grade;

  public Enrolement(Student student, Course course) {
    this.student = student;
    //this.semister = semister; //add later
    this.course = course;
    grade = null;// Starts ungraded until setGrade() is called
    student.addToEnrolments(this);
    course.addToEnrolments(this);
  }

  public void setGrade(double grade) {
    this.grade = grade;
  }

  public Student getStudent() {
    return student;
  }

  public Course getCourse() {
    return course;
  }

  public Semister getSemister() {
    return semister;
  }

  public String getGrade() {
    return grade == null ? "Not graded" : String.valueOf(grade);
  }

}
