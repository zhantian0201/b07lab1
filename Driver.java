import java.io.File;
public class Driver{
    public static void main(String[] args){
        Polynomial p0 = new Polynomial();
        System.out.println("p0(3) = " + p0.evaluate(3));

        double[] coeff1 = {5, -2, 6};
        int[] exp1 = {0, 2, 4};
        Polynomial p1 = new Polynomial(coeff1, exp1); // 5 - 2x^2 + 6x^4

        double[] coeff2 = {1, 2, 1};
        int[] exp2 = {0, 1, 2};
        Polynomial p2 = new Polynomial(coeff2, exp2); // 1 + 2x + x^2

        System.out.println("p1(2) = " + p1.evaluate(2));
        System.out.println("p2(2) = " + p2.evaluate(2));

        Polynomial sum = p1.add(p2);
        System.out.println("p1 + p2 evaluated at x=1: " + sum.evaluate(1));

        Polynomial product = p1.multiply(p2);
        System.out.println("p1 * p2 evaluated at x=1: " + product.evaluate(1));

        if (p2.hasRoot(-1)) {
            System.out.println("-1 is a root of p2");
        } else {
            System.out.println("-1 is not a root of p2");
        }

        try {
            Polynomial pFile = new Polynomial(new File("poly1.txt"));
            System.out.println("Polynomial read from poly1 evaluated at x=1: " + pFile.evaluate(1));
        } catch (Exception e) {
            System.out.println("Error reading polynomial from file: " + e.getMessage());
        }

        sum.saveToFile("sum.txt");
        product.saveToFile("product.txt");
        System.out.println("Saved sum and product polynomials to sum.txt and product.txt");
    }
}