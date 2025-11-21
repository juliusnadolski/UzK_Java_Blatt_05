package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 299;
        int digits = 0;
        int[] a = new int[9];
        int temp = n;

        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                digits = digits + 1;
                temp = temp / 10;
            }
        }
        System.out.println("digits: " + digits);

        int index = a.length - 1;
        temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            a[index] = digit;
            index = index - 1;
            temp = temp / 10;
        }
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
