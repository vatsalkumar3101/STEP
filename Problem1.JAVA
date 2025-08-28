import java.util.*;

public class Problem1 {
    public static String manualReplace(String text, String find, String replace) {
        StringBuilder ans = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            int idx = text.indexOf(find, i);
            if (idx == -1) {
                ans.append(text.substring(i));
                break;
            }
            ans.append(text, i, idx);
            ans.append(replace);
            i = idx + find.length();
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();
        System.out.print("Enter word to find: ");
        String find = sc.nextLine();
        System.out.print("Enter word to replace: ");
        String replace = sc.nextLine();
        String manual = manualReplace(text, find, replace);
        String builtin = text.replace(find, replace);
        System.out.println("\nAfter manual replace: " + manual);
        System.out.println("Using built-in replace: " + builtin);
        System.out.println("Both same? " + manual.equals(builtin));
    }
}
