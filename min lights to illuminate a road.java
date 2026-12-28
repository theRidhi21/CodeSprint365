class Solution {
    public int minLights(int[] lights) {
        int[] a=new int[lights.length];
        int n=lights.length,max=0,min=0,c=0;
        int diff[]=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
            max=Math.max(0,i-lights[i]);
            min=Math.min(n-1,i+lights[i]);
            diff[max]++;
            diff[min+1]--;
            }
        }
        if(diff[0]>0){
            a[0]=1;
        }
        for(int i=1;i<n;i++){
            diff[i]=diff[i]+diff[i-1];
            if(diff[i]>0){
                a[i]=1;
            }else{
                a[i]=0;
            }
        }
        int k=0;c=0;
        for(int i=0;i<n;i++){
            if(a[i]==0){
                c++;
            }else{
                k+=(c+2)/3;c=0;
            }
        }
        if(c!=0){
            k+=(c+2)/3;
        }
        System.out.println(Arrays.toString(a));
System.out.println("c = " + c);
System.out.println("k = " + k);
        return k;
    }
}

(or)
Works only for small cases;

class Solution {
    public int minLights(int[] lights) {
        int[] a=new int[lights.length];
        int n=lights.length,max=0,min=0,c=0;
        for(int i=0;i<n;i++){
            if(lights[i]>0){
            max=Math.max(0,i-lights[i]);
            min=Math.min(n-1,i+lights[i]);
            for(int j=max;j<=min;j++){
                if(a[j]==0){
                    a[j]=1;c++;
                }
            }
            }
        }
        int k=0;c=0;
        for(int i=0;i<n;i++){
            if(a[i]==0){
                c++;
            }else{
                k+=(c+2)/3;c=0;
            }
        }
        if(c!=0){
            k+=(c+2)/3;
        }
        System.out.println(Arrays.toString(a));
System.out.println("c = " + c);
System.out.println("k = " + k);
        return k;
    }
}
