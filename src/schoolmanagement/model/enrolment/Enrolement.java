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
    if (student == null) {
      throw new IllegalArgumentException("Student must not be null");
    }
    if (course == null) {
      throw new IllegalArgumentException("Course must not be null");
    }
    this.student = student;
    this.course = course;
    // this.semister = semister; //add later
    grade = null;// Starts ungraded until setGrade() is called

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

  public void setGrade(Double grade) {

    if (grade == null || grade < 0.0 || grade > 100.0) {
      throw new IllegalArgumentException("Grade should be between the range" + grade);
    }
    this.grade = grade;

  }

  public Double getGrade() {
    if (grade == null)
      return null;
    return grade;

  }

}
