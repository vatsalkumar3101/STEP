import java.util.*;

public class ProblemHW2 {
    public static int[] analyze(String p) {
        int up=0,lo=0,d=0,sp=0;
        for(char c:p.toCharArray()){
            if(c>='A'&&c<='Z')up++;
            else if(c>='a'&&c<='z')lo++;
            else if(c>='0'&&c<='9')d++;
            else sp++;
        }
        return new int[]{up,lo,d,sp};
    }
    public static int score(String p) {
        int[] a=analyze(p);
        int s=0;
        if(p.length()>8)s+=(p.length()-8)*2;
        if(a[0]>0)s+=10;
        if(a[1]>0)s+=10;
        if(a[2]>0)s+=10;
        if(a[3]>0)s+=10;
        if(p.contains("123")||p.contains("abc")||p.toLowerCase().contains("qwerty"))s-=10;
        return s;
    }
    public static String strength(int s){
        if(s<=20)return "Weak";
        else if(s<=50)return "Medium";
        else return "Strong";
    }
    public static String generate(int len){
        String up="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lo="abcdefghijklmnopqrstuvwxyz";
        String d="0123456789";
        String sp="!@#$%^&*";
        Random r=new Random();
        StringBuilder sb=new StringBuilder();
        sb.append(up.charAt(r.nextInt(up.length())));
        sb.append(lo.charAt(r.nextInt(lo.length())));
        sb.append(d.charAt(r.nextInt(d.length())));
        sb.append(sp.charAt(r.nextInt(sp.length())));
        String all=up+lo+d+sp;
        for(int i=4;i<len;i++) sb.append(all.charAt(r.nextInt(all.length())));
        List<Character> list=new ArrayList<>();
        for(char c:sb.toString().toCharArray())list.add(c);
        Collections.shuffle(list);
        StringBuilder res=new StringBuilder();
        for(char c:list)res.append(c);
        return res.toString();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("How many passwords? ");
        int n=sc.nextInt(); sc.nextLine();
        System.out.println("\nPassword\tLen\tUpper\tLower\tDigits\tSpecial\tScore\tStrength");
        for(int i=0;i<n;i++){
            System.out.print("Enter password "+(i+1)+": ");
            String p=sc.nextLine();
            int[] a=analyze(p);
            int s=score(p);
            System.out.println(p+"\t"+p.length()+"\t"+a[0]+"\t"+a[1]+"\t"+a[2]+"\t"+a[3]+"\t"+s+"\t"+strength(s));
        }
        System.out.print("\nGenerate strong password of length: ");
        int len=sc.nextInt();
        System.out.println("Suggested: "+generate(len));
    }
}
