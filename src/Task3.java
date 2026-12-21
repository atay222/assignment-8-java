import java.util.Scanner;

class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Rectangle[] rectangles = new Rectangle[n];

        for (int i = 0; i < n; i++) {
            int width = sc.nextInt();
            int height = sc.nextInt();

            rectangles[i] = new Rectangle(width, height);
        }

        for (int i = 0; i < n; i++) {
            System.out.println(rectangles[i].area());
        }

        sc.close();
    }
}