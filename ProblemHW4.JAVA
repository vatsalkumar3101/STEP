import java.util.*;

public class ProblemHW4 {
    public static boolean valid(String exp){
        int bal=0;
        for(char c:exp.toCharArray()){
            if(!(Character.isDigit(c)||"+-*/() ".indexOf(c)>=0))return false;
            if(c=='(')bal++;
            if(c==')')bal--;
            if(bal<0)return false;
        }
        return bal==0;
    }
    public static int eval(String exp){
        Stack<Integer> nums=new Stack<>();
        Stack<Character> ops=new Stack<>();
        int i=0;
        while(i<exp.length()){
            char c=exp.charAt(i);
            if(c==' '){i++;continue;}
            if(Character.isDigit(c)){
                int j=i;
                while(j<exp.length()&&Character.isDigit(exp.charAt(j)))j++;
                nums.push(Integer.parseInt(exp.substring(i,j)));
                i=j;
            }else if(c=='('){ops.push(c);i++;}
            else if(c==')'){
                while(ops.peek()!='(')calc(nums,ops);
                ops.pop();i++;
            }else{
                while(!ops.isEmpty()&&prec(ops.peek())>=prec(c))calc(nums,ops);
                ops.push(c);i++;
            }
        }
        while(!ops.isEmpty())calc(nums,ops);
        return nums.pop();
    }
    public static int prec(char c){ if(c=='+'||c=='-')return 1; if(c=='*'||c=='/')return 2; return 0;}
    public static void calc(Stack<Integer> nums,Stack<Character> ops){
        int b=nums.pop(),a=nums.pop(); char op=ops.pop();
        if(op=='+')nums.push(a+b);
        else if(op=='-')nums.push(a-b);
        else if(op=='*')nums.push(a*b);
        else nums.push(a/b);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter expression: ");
        String exp=sc.nextLine();
        if(!valid(exp)){System.out.println("Invalid");return;}
        int res=eval(exp);
        System.out.println("Result: "+res);
    }
}
