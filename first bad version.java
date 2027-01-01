public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1,h=n,m,c=0;
        while(l<=h){
            m=l+(h-l)/2;    // (h-l)/2 is used so integer does not overflow
            if(isBadVersion(m)){
                c=m;
                h=m-1;
            }else{
                l=m+1;
            }
        }
        return c;
    }
}
