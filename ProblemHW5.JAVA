import java.util.*;

public class ProblemHW5 {
    public static List<String[]> parse(String input){
        List<String[]> rows=new ArrayList<>();
        String[] lines=input.split("\n");
        for(String line:lines)rows.add(line.split(","));
        return rows;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter CSV data (end with empty line):");
        StringBuilder sb=new StringBuilder();
        while(true){
            String line=sc.nextLine();
            if(line.isEmpty())break;
            sb.append(line).append("\n");
        }
        List<String[]> data=parse(sb.toString());
        System.out.println("\nFormatted Data:");
        for(String[] row:data){
            for(String f:row)System.out.print(f.trim()+"\t");
            System.out.println();
        }
        System.out.println("\nTotal Records: "+data.size());
    }
}
