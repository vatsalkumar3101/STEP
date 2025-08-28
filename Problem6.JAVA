import java.util.*;

public class Problem6 {
    public static List<String> splitWords(String text) {
        List<String> words = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                if (start < i) words.add(text.substring(start, i));
                start = i + 1;
            }
        }
        if (start < text.length()) words.add(text.substring(start));
        return words;
    }
    public static List<String> justify(String text, int width) {
        List<String> words = splitWords(text);
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        int count = 0;
        for (String w : words) {
            if (count + w.length() + (line.length() == 0 ? 0 : 1) > width) {
                lines.add(line.toString());
                line = new StringBuilder(w);
                count = w.length();
            } else {
                if (line.length() > 0) { line.append(" "); count++; }
                line.append(w); count += w.length();
            }
        }
        if (line.length() > 0) lines.add(line.toString());
        return lines;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter width: ");
        int width = sc.nextInt();
        List<String> lines = justify(text, width);
        System.out.println("\nFormatted:");
        int i = 1;
        for (String l : lines) System.out.println(i++ + ". " + l);
    }
}
