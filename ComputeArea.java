public class ComputeArea {
    public static void main(String[] args) {
        final double PI = 3.14;
        double base = 4.0;
        double height = 6.0;
        double radius = 8.0;

        double areaOfSquare = base * base;
        double areaOfTriangle = 0.5 * base * height;
        double areaOfCircle = PI * radius * radius;

        System.out.println("The area of square is "+ areaOfSquare + "\n"
        +"The area of triangle is "+ areaOfTriangle + "\n"
        +"The area of circle is " + areaOfCircle);
        
    }
}
