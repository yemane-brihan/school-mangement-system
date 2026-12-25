package schoolmanagement.model.enrolment;

//import java.util.Objects;
import schoolmanagement.model.course.Course;
import schoolmanagement.model.semister.Semister;
import schoolmanagement.model.student.Student;

public class Enrolement {
  private Student student;
  private Course course;
  private Semister semister;
  private Double grade;

  public Enrolement(Student student, Course course,Semister semister) {
    if (student == null) {
      throw new IllegalArgumentException("Student must not be null");
    }
    if (course == null) {
      throw new IllegalArgumentException("Course must not be null");
    }

    if (student.isEnrolledIn(course)) {
      throw new IllegalStateException("Student is already enrolled in this course");
    }
    this.student = student;
    this.course = course;
    student.addToEnrolments(this);
    course.addToEnrolments(this);
     this.semister = semister; //add later
    grade = null;// Starts ungraded until setGrade() is called

  }

  // @Override
  // public boolean equals(Object enrolement) {
  // for (Enrolement e : student.getEnrolements()) {
  // if (e.getCourse().getCourseId() == enrolement.getCourse().getCourseId()) {

  // }
  // }
  // return false;
  // }

  // @Override
  // public int hashCode() {
  // return Objects.hash(student, course);
  // }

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

    if (grade == null)
      throw new IllegalArgumentException("Grade must not null");
    if (grade < 0.0 || grade > 100.0)
      throw new IllegalArgumentException("Grade out of Range");

    this.grade = grade;

  }

  public Double getGrade() {
    if (grade == null)
      return null;
    return grade;

  }

  public String toString() {
    return student.getPerson().getName() + "" + course.getTitel() + " " + semister + "" + grade;
  }

}
