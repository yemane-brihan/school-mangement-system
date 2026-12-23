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
    // this.semister = semister; //add later
    this.course = course;
    grade = null;// Starts ungraded until setGrade() is called
    if (student != null && course != null) {
      student.addToEnrolments(this);
      course.addToEnrolments(this);

    }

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
    if(student!=null&&course!=null){
 if (grade == null || grade < 0.0 || grade > 100.0) {
      throw new IllegalArgumentException("Grade should be between the range" + grade);
    }
    this.grade = grade;
  }
  else{
    System.out.println("First register to set grade");
  }
    }
   

  public Double getGrade() {
    if (grade == null)
      return null;
    return grade;

  }

}
