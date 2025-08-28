import java.util.*;

public class Problem4 {
    public static String encrypt(String text, int shift) {
        StringBuilder res = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') res.append((char)('A' + (c - 'A' + shift) % 26));
            else if (c >= 'a' && c <= 'z') res.append((char)('a' + (c - 'a' + shift) % 26));
            else res.append(c);
        }
        return res.toString();
    }
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter shift: ");
        int shift = sc.nextInt();
        String enc = encrypt(text, shift);
        String dec = decrypt(enc, shift);
        System.out.println("\nEncrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}
