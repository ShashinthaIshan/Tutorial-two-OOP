public class Main {
    public static void main(String[] args) {
        Circle circle1=new Circle(4.5);
        System.out.println(circle1.getradius());
        System.out.println(circle1.getArea());

        /*Student class*/
        Student sd1=new Student("Shashintha", 18, "shashinthaishan@gmail.com", 12345);
        System.out.println(sd1.getEmail());
        sd1.setEmail("W2120656@westminster.ac.lk");
        System.out.println(sd1.getEmail());
        System.out.println(sd1.getidNumber());


        /*Teacher class*/
        Teacher teacher1=new Teacher("Mr. Perera", 45, "perera@gmail.com", 1001, 85000.50);
        System.out.println(teacher1.getEmail());
        teacher1.setEmail("ishan@gamil.com");
        System.out.println(teacher1.getEmail());
        System.out.println(teacher1.getSalary());


        /* Cylinder class*/
        Cylinder cylinder1=new Cylinder(3.0, 5.0);
        cylinder1.getArea();
    }

}