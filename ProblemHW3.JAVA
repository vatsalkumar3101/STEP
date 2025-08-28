import java.util.*;

public class ProblemHW3 {
    public static char[] uniqueChars(String s){
        String u="";
        for(char c:s.toCharArray())if(u.indexOf(c)==-1)u+=c;
        return u.toCharArray();
    }
    public static int[] freq(String s,char[] u){
        int[] f=new int[u.length];
        for(char c:s.toCharArray()){
            int idx=new String(u).indexOf(c);
            f[idx]++;
        }
        return f;
    }
    public static String[][] mapping(char[] u,int[] f){
        String[][] map=new String[u.length][2];
        List<Integer> idx=new ArrayList<>();
        for(int i=0;i<u.length;i++)idx.add(i);
        idx.sort((a,b)->f[b]-f[a]);
        for(int i=0;i<idx.size();i++){
            int j=idx.get(i);
            map[j][0]=String.valueOf(u[j]);
            map[j][1]=Integer.toString(i);
        }
        return map;
    }
    public static String compress(String s,String[][] map){
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            for(String[] m:map)if(m[0].charAt(0)==c)sb.append(m[1]);
        }
        return sb.toString();
    }
    public static String decompress(String comp,String[][] map){
        StringBuilder sb=new StringBuilder();
        for(char c:comp.toCharArray()){
            for(String[] m:map)if(m[1].equals(String.valueOf(c)))sb.append(m[0]);
        }
        return sb.toString();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter text: ");
        String s=sc.nextLine();
        char[] u=uniqueChars(s);
        int[] f=freq(s,u);
        String[][] map=mapping(u,f);
        String comp=compress(s,map);
        String dec=decompress(comp,map);
        System.out.println("\nChar\tFreq\tCode");
        for(int i=0;i<u.length;i++)System.out.println(u[i]+"\t"+f[i]+"\t"+map[i][1]);
        System.out.println("\nOriginal: "+s);
        System.out.println("Compressed: "+comp);
        System.out.println("Decompressed: "+dec);
        double eff=(1-(comp.length()/(double)s.length()))*100;
        System.out.println("Efficiency: "+eff+"%");
    }
}
