public class AreaVisitor implements ShapeVisitor{

    @Override
    public void visit(Circle circle) {
        double area  = Math.PI * circle.radius * circle.radius;
        System.out.println("Area of a circle is:" + area);
    }

    @Override
    public void visit(Rectangle rectangle) {
        double area = rectangle.width * rectangle.length;
        System.out.println("Area of a Reactagle is: " + area);
    }
}
