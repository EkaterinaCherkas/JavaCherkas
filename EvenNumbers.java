public class EvenNumbers {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        StringBuilder evenNum = new StringBuilder();
        evenNum.append("Чётные числа в массиве [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]: ");

        for (int num : numbers) {
            if (num % 2 == 0) {
                evenNum.append(num).append(" ");
            }
        }

        System.out.println(evenNum.toString());
    }
}