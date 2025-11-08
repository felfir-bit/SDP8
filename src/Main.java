public class Main {
    public static void main(String[] args){
        Shape circle = new Circle(3.9);
        Shape rectangle = new Rectangle(68, 56);


        ShapeVisitor printer = new PrintVisitor();
        ShapeVisitor area = new AreaVisitor();

        circle.accept(printer);
        rectangle.accept(printer);

        circle.accept(area);
        rectangle.accept(area);

        System.out.println("Drake is the goat!");;
    }
}
