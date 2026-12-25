package schoolmanagement.model.course;

import java.util.ArrayList;

import schoolmanagement.model.employee.EmployementStatus;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.teacher.Teacher;

public class Course {

    private int courseId;
    private String title;
    private Teacher teacher;
    private ArrayList<Enrolement> enrolements = new ArrayList<>();

    public Course(int courseId, String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title must not be null");
        }

        setCourseId(courseId);
        setTitle(title);

    }

    public void addToEnrolments(Enrolement enrolement) {
        enrolements.add(enrolement);
    }

    public String getTitel() {
        return title;
    }

    public void displayEnrolements() {
        for (Enrolement enrolement : enrolements) {
            System.out.println(enrolement.toString());
        }
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setTeacher(Teacher teacher) {
         if (teacher == null) {
            throw new IllegalArgumentException("Teacher must not be null");
        }

        if (this.teacher != null && this.teacher != teacher) {
            this.teacher.removeFromeCourse(this);
        }
        if(teacher.getEmployementStatus() == EmployementStatus.TERMINATED){
            return ;

        }
       
        this.teacher = teacher;
        teacher.addToCourse(this);

    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCourseId(int courseId) {

        this.courseId = courseId;
    }

    public ArrayList<Enrolement> getEnrolemntes() {
        return enrolements;
    }

    @Override
    public String toString() {
        return teacher + "courseId:" + courseId + "Title" + title;
    }
}
