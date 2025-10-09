public class Student extends Person{
  private int idNumber;

  public Student(String name,int age,String email,int idNumber){
        super(name, age, email);
        this.idNumber=idNumber;

  }

  public int getidNumber(){
      return idNumber;
  }


}
