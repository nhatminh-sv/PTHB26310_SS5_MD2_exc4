package baitap;

import java.util.Random;
import java.util.Scanner;

public class RandomStringGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        System.out.print("Nhập độ dài chuỗi: ");
        int n = sc.nextInt();

        if (n < 1 || n > 1000) {
            System.out.println("Độ dài không hợp lệ!");
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int index = random.nextInt(chars.length());

            sb.append(chars.charAt(index));
        }

        System.out.println("Chuỗi ngẫu nhiên:");
        System.out.println(sb.toString());

        sc.close();
    }
}