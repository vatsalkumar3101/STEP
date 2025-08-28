import java.util.*;

public class Problem3 {
    public static void testString(int n) {
        long start = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < n; i++) s += "x";
        long end = System.currentTimeMillis();
        System.out.println("String (+): " + (end - start) + " ms");
    }
    public static void testBuilder(int n) {
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append("x");
        long end = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (end - start) + " ms");
    }
    public static void testBuffer(int n) {
        long start = System.currentTimeMillis();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < n; i++) sb.append("x");
        long end = System.currentTimeMillis();
        System.out.println("StringBuffer: " + (end - start) + " ms");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of iterations: ");
        int n = sc.nextInt();
        testString(n);
        testBuilder(n);
        testBuffer(n);
    }
}
