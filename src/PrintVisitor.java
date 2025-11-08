public class PrintVisitor implements ShapeVisitor{
    @Override
    public void visit(Circle circle) {
        System.out.println("This is circle and its radius is: " + circle.radius);
    }

    @Override
    public void visit(Rectangle rectangle) {
        System.out.println("this is rectangle and it has two sides" + rectangle.width + rectangle.length);
    }
}
