package schoolmanagement.model.person;

public class Person {

    private String name;
    private int age;
    private String address;
    private long secuirtyNo;
    private String phoneNumber;
    private String email;
    private Gender gender;
    private PersonalStatus status;

    public Person(String name, int age, String address, String phoneNumber, String email,PersonalStatus status) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.email = email;

    }

    public void setPersonalStatus(PersonalStatus status){
        this.status =status;

    }
    public Person(String name, int age, String address, String phoneNumber, String email, PersonalStatus status,
            long secuirtyNo) {
        this(name, age, address, phoneNumber, email,status);
        this.secuirtyNo = secuirtyNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public long getSecurityNo() {
        return secuirtyNo;
    }

    public String getPhoneNo() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public PersonalStatus getStatus() {
        return status;
    }

    public Gender getGender(){
        return  gender;
    }

    public String toString() {
        return "name " + name + " age " + age + " address " + address + " id " + secuirtyNo +"  Status "+status;
    }
}
