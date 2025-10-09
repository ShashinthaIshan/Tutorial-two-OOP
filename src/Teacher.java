public class Teacher extends Person {
    private double salary;

    public Teacher(){
        super("",0,"");
        this.salary = 0.0;
    }

    public Teacher(String name,int age,String email,int idNumber,double salary){
        super(name, age, email);
        this.salary=salary;

    }

    public double getSalary(){
        return salary;
    }

}
