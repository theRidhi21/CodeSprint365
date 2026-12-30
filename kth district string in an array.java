class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> l=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int c=0;
            for(int j=i+1;j<arr.length;j++){
                if(!arr[i].equals("") && arr[i].equals(arr[j])){
                    c++;arr[j]="";
                }
            }
            if(c==0 && !arr[i].equals("")){
                l.add(arr[i]);
            }else{
                arr[i]="";
            }
        }
        if(l.size()<k){
            return "";
        }else{
            return l.get(k-1);
        }
    }
}
