public class Circle {
    private  double radius;
    private String color;

    public Circle(){
        this.radius=1;
        this.color="blue";
    }

    public Circle (double r){
        this.radius=r;
    }

    public double getradius(){
        return radius;
    }

    public double getArea(){
        return Math.PI * radius * radius;
    }

}

