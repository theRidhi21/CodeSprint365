class Solution {
    public int minDeletion(String s, int k) {
        int c=0;
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==0){
                c++;
            }
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);int i=0,t=0;
        int del=c-k;
        int ans=0;
        for(int j=0;j<freq.length && del>0;j++){
            if(freq[j]!=0){
            ans+=freq[j];
            del--;
            }
        }
        return ans;
    }
}
