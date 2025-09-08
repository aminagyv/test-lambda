public class Main {
    public static void main(String[] args) {
        MathOperation Addition=(a, b) -> a+b;

        MathOperation Subtraction=(a, b) -> a-b;

        MathOperation Multiplication=(a, b) -> a*b;

        MathOperation Division=(a, b) -> a/b;




        System.out.println(Addition.operate(10,2));
        System.out.println(Subtraction.operate(10,2));
        System.out.println(Multiplication.operate(10,2));
        System.out.println(Division.operate(10,2));

    }
}
