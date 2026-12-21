package schoolmanagement.model.course;
import java.util.ArrayList;
import schoolmanagement.model.enrolment.Enrolement;
import schoolmanagement.model.teacher.Teacher;

public class Course {
    private int courseId;
    private String title;
    private Teacher teacher;
    private ArrayList<Enrolement> enrolements = new ArrayList<>();

    public Course(int courseId, String title, Teacher teacher) {
        setCourseId(courseId);
        setTeacher(teacher);
        setTitle(title);
    }

    public String getTitel() {
        return title;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;

    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}
