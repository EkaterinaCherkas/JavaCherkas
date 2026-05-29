public class ComparingNumbers {
    public static void main(String[] args) {
        String inputA = "14";
        String inputB = "17";

        int a = Integer.parseInt(inputA);
        int b = Integer.parseInt(inputB);

        StringBuilder comparing = new StringBuilder();
        if (a > b) {
            comparing.append("a > b");
        } else if (a < b) {
            comparing.append("a < b");
        } else {
            comparing.append("a = b");
        }
        System.out.println(comparing.toString());

        System.out.println("Результаты вычислений:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        if (b != 0) {
            System.out.println("a / b = " + (a / b));
            if (a % b != 0) {
                System.out.println("Остаток от деления: " + (a % b));
            }
        } else {
            System.out.println("a / b = Деление на ноль невозможно!");
        }

        System.out.println();

    }
}