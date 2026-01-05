//  241RDB316  Vladislav Ebert
import java.util.Scanner;
import java.lang.Math;

public class Main {
    public static void main(String[] args) {

        double a, b, c;
        Scanner sc = new Scanner(System.in);

        System.out.println("First side = ");
        a = sc.nextDouble();

        System.out.println("Second side = ");
        b = sc.nextDouble();

        System.out.println("Third side = ");
        c = sc.nextDouble();

        if ((a >= b + c) || (b >= a + c) || (c >= a + b)) {
            System.out.println("does not exist");
        } else if ((a == b) && (b == c)) {
            System.out.println("equilateral triangle");
        } else if ((a == b) || (b == c) || (a == c)) {
            System.out.println("isosceles triangle");
        } else if ((a == Math.sqrt(b * b + c * c)) || (b == Math.sqrt(a * a + c * c)) || c == Math.sqrt(b * b + a * a)) {
            System.out.println("right-angled triangle");
        }else {
            System.out.println("scalene");
        }
    }
}

