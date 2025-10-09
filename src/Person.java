public class Person {
    private String name;
    private int age;
    private String email;

    public Person(String name,int age,String email){
        this.age=age;
        this.email=email;
        this.name=name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String newemail){
        email=newemail;
    }

}


