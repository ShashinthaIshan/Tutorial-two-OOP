public class Main {
    public static void main(String[] args) {
        Circle circle1=new Circle(4.5);
        System.out.println(circle1.getradius());
        System.out.println(circle1.getArea());

        Student sd1=new Student("Shashintha", 18, "shashinthaishan@gmail.com", 12345);
        System.out.println(sd1.getEmail());
        sd1.setEmail("W2120656@westminster.ac.lk");
        System.out.println(sd1.getEmail());
        System.out.println(sd1.getidNumber());

    }
}