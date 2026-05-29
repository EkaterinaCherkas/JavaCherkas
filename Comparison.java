

public class Comparison {

    public static void main(String[] args) {
        StringBuilder strA = new StringBuilder("Вечерок");
        StringBuilder strB = new StringBuilder("Добрый вечер");

        String s1 = strA.toString();
        String s2 = strB.toString();

        if (s1.equals(s2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        System.out.println();
    }
}