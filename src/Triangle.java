public class Triangle extends Shape{
    private double SideA;
    private double SideB;
    private double SideC;
    public Triangle(String color,double SideA,double SideB,double SideC) {
        super(color);
        this.SideA = SideA;
        this.SideB = SideB;
    }
    public double getPerimeter() {
        return SideA+SideB+SideC;
    }
    public double getArea() {
        double s=getPerimeter()/2;
        return Math.sqrt(s*(s-SideA)*(s-SideB)*(s-SideC));
    }
}
