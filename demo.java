public class demo {
    public static void main(String[] args) {
        System.out.println("Hello Tiny Engine!");

        int a = 6;
        int b = 9;
        System.out.println("sum = " + add(a, b));
    }

    private static int add(int left, int right) {
        return left + right;
    }
}
