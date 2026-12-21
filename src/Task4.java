import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Temperature[] temperatures = new Temperature[n];

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();

            temperatures[i] = new Temperature(city, value);

            if (value > max) {
                max = value;
            }
        }

        for (int i = 0; i < n; i++) {
            if (temperatures[i].value == max) {
                System.out.println(temperatures[i].city + " " +
                        temperatures[i].value);
            }
        }

        sc.close();
    }
}