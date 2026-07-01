package basics;
class Calculate {

    public void addition() {
        System.out.println("Addition = "+ (20 + 30));
    }

    public int subtraction() {
        return 50 - 20;
    }

    public void multiplication(int a, int b) {
        System.out.println("Multilication = " + (a * b));
    }

    public int division(int a, int b) {
        return a / b;
    }
}

public class MethodTypes {
    public static void main(String[] args) {
        Calculate calculator = new Calculate();

        calculator.addition();

        System.out.println("Substraction = " + calculator.subtraction());

        calculator.multiplication(10, 5);

        System.out.println("Division = " + calculator.division(20, 5));


    }
}
