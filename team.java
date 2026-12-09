import java.util.*;
public class slen{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int c=0;
        while(t--!=0){
            int l=0,n;
            for(int i=0;i<3;i++){
                n=sc.nextInt();
                if(n==1){
                    l++;
                }
            }
            if(l>1){
                c++;
            }
        }
        System.out.println(c);
    }
}
