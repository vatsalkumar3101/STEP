import java.util.*;

public class ProblemHW1 {
    public static List<String> splitWords(String s) {
        List<String> list = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isLetter(c)) {
                if (start < i) list.add(s.substring(start, i));
                start = i + 1;
            }
        }
        if (start < s.length()) list.add(s.substring(start));
        return list;
    }
    public static int distance(String a, String b) {
        int[][] dp = new int[a.length()+1][b.length()+1];
        for (int i=0;i<=a.length();i++) dp[i][0]=i;
        for (int j=0;j<=b.length();j++) dp[0][j]=j;
        for (int i=1;i<=a.length();i++) {
            for (int j=1;j<=b.length();j++) {
                if (a.charAt(i-1)==b.charAt(j-1)) dp[i][j]=dp[i-1][j-1];
                else dp[i][j]=1+Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
            }
        }
        return dp[a.length()][b.length()];
    }
    public static String suggest(String word,String[] dict) {
        int min=1000; String sug=word;
        for (String d:dict) {
            int dis=distance(word,d);
            if (dis<min) { min=dis; sug=d; }
        }
        return (min<=2)?sug:word;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sent=sc.nextLine();
        System.out.print("Enter dictionary size: ");
        int n=sc.nextInt(); sc.nextLine();
        String[] dict=new String[n];
        for(int i=0;i<n;i++){ System.out.print("Word "+(i+1)+": "); dict[i]=sc.nextLine(); }
        List<String> words=splitWords(sent);
        System.out.println("\nWord\tSuggestion\tDistance\tStatus");
        for(String w:words){
            String sug=suggest(w,dict);
            int dis=distance(w,sug);
            System.out.println(w+"\t"+sug+"\t"+dis+"\t"+(w.equals(sug)?"Correct":"Misspelled"));
        }
    }
}
