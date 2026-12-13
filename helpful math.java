import java.util.*;
public class nr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int c1=0,c2=0,c3=0;
        for(int i=0;i<s.length();i++) {
            if(Character.isDigit(s.charAt(i))) {
                if(s.charAt(i)=='1') {
                    c1++;
                } else if(s.charAt(i)=='2') {
                    c2++;
                } else {
                    c3++;
                }
            }
        }
        boolean first = true;
        if(c1>0) {
            System.out.print(1);
            first = false;
            for(int i=1;i<c1;i++) {
                System.out.print("+1");
            }
        }

        if(c2>0) {
            if(!first){
                 System.out.print("+");
            }
            System.out.print(2);
            first = false;
            for(int i=1;i<c2;i++) {
                System.out.print("+2");
            }
        }
        if(c3>0) {
            if(!first){
             System.out.print("+");   
            }
            System.out.print(3);
            for(int i=1;i<c3;i++) {
                System.out.print("+3");
            }
        }
    }
}
