import java.util.*;

public class Problem5 {
    public static boolean isValid(String email) {
        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        return at > 0 && at == lastAt && dot > at + 1 && dot < email.length() - 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many emails? ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] emails = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter email " + (i + 1) + ": ");
            emails[i] = sc.nextLine();
        }
        int valid = 0, invalid = 0, totalLen = 0;
        HashMap<String,Integer> map = new HashMap<>();
        System.out.println("\nEmail\t\tUsername\tDomain\tExt\tValid?");
        for (String e : emails) {
            if (isValid(e)) {
                valid++;
                int at = e.indexOf('@');
                int dot = e.lastIndexOf('.');
                String user = e.substring(0, at);
                String domain = e.substring(at + 1);
                String ext = e.substring(dot + 1);
                totalLen += user.length();
                map.put(domain, map.getOrDefault(domain, 0) + 1);
                System.out.println(e + "\t" + user + "\t" + domain + "\t" + ext + "\tYes");
            } else {
                invalid++;
                System.out.println(e + "\t-\t-\t-\tNo");
            }
        }
        String common = "-";
        int max = 0;
        for (String d : map.keySet()) {
            if (map.get(d) > max) {
                max = map.get(d);
                common = d;
            }
        }
        System.out.println("\nValid: " + valid);
        System.out.println("Invalid: " + invalid);
        if (valid > 0) System.out.println("Avg username length: " + (totalLen / valid));
        System.out.println("Most common domain: " + common);
    }
}
