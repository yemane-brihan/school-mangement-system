package schoolmanagement.model.student;

import schoolmanagement.model.person.Person;

public class Student  {
 private Person person;
 private  int studentId;
 private double grade;

 public Student(Person person,int studentId,double grade){
    this.person = person;
    this.grade =grade;
    this.studentId =studentId;
 }

 public Person getPerson(){
return  person;

 }

    @Override
    public String toString() {
        return  person+ "cgpa" + grade + " Studnet id " + studentId;
    }
}