public class Cylinder extends Circle{
    private double height;

    public Cylinder(double r,double height){
        super(r);
        this.height =height;
    }
    public double getArea() {
        // Surface area of cylinder = 2πr(r + h)
        double r = super.getradius();
        System.out.println((2 * Math.PI * r * (r + height)));
        return 2 * Math.PI * r * (r + height);
    }

}
