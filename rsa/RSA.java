package com.rsa;
import java.util.Scanner;

public class RSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the message: ");
        String message = sc.nextLine();

        System.out.print("Enter first prime number (p): ");
        int p = sc.nextInt();
        System.out.print("Enter second prime number (q): ");
        int q = sc.nextInt();

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        int e = 2;
        while (e < phi) {
            if (gcd(e, phi) == 1) break;
            e++;
        }

        int d = 0;
        for (int i = 1; i < phi; i++) {
            if ((e * i) % phi == 1) {
                d = i;
                break;
            }
        }

        System.out.println("\n--- RSA Key Generation ---");
        System.out.println("n = " + n);
        System.out.println("phi(n) = " + phi);
        System.out.println("e (public exponent) = " + e);
        System.out.println("Public Key = {" + e + ", " + n + "}");
        System.out.println("d (private key) = " + d);

        int[] cipher = new int[message.length()];
        System.out.println("\n--- Encryption Process ---");
        System.out.printf("%-10s %-10s %-10s\n", "Char", "ASCII", "Cipher");
        for (int i = 0; i < message.length(); i++) {
            int ascii = (int) message.charAt(i);
            cipher[i] = powerMod(ascii, e, n);
            System.out.printf("%-10c %-10d %-10d\n", message.charAt(i), ascii, cipher[i]);
        }

        char[] decrypted = new char[message.length()];
        for (int i = 0; i < cipher.length; i++) {
            int decryptedVal = powerMod(cipher[i], d, n);
            decrypted[i] = (char) decryptedVal;
        }

        System.out.println("\n--- Decryption ---");
        System.out.println("Decrypted Message: " + new String(decrypted));

        sc.close();
    }

    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static int powerMod(int base, int exp, int mod) {
        int result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            exp >>= 1;
            base = (base * base) % mod;
        }
        return result;
    }
}