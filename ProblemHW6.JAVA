import java.util.*;

public class ProblemHW6 {
    public static String category(String ext){
        if(ext.equals("txt")||ext.equals("doc"))return "Document";
        if(ext.equals("jpg")||ext.equals("png"))return "Image";
        if(ext.equals("mp3")||ext.equals("wav"))return "Audio";
        return "Other";
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("How many files? ");
        int n=sc.nextInt(); sc.nextLine();
        String[] files=new String[n];
        for(int i=0;i<n;i++){ System.out.print("Enter file "+(i+1)+": "); files[i]=sc.nextLine(); }
        System.out.println("\nFile\tCategory\tNew Name");
        int d=0,i=0,a=0,o=0;
        for(String f:files){
            int dot=f.lastIndexOf('.');
            String name=f.substring(0,dot);
            String ext=f.substring(dot+1);
            String cat=category(ext);
            if(cat.equals("Document"))d++;
            else if(cat.equals("Image"))i++;
            else if(cat.equals("Audio"))a++;
            else o++;
            String newName=cat+"_"+name+"."+ext;
            System.out.println(f+"\t"+cat+"\t"+newName);
        }
        System.out.println("\nDocuments: "+d+" Images: "+i+" Audio: "+a+" Other: "+o);
    }
}
