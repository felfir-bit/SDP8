public class Rectangle implements Shape{

    double width;
    double length;

    Rectangle(double width, double length){
        this.length = length;
        this.width = width;



    }

    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);

    }
}
