class Solution {
    public int findCenter(int[][] edges) {
        int a[]=new int[edges.length+2];int max=0,c=0;
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<2;j++){
                a[edges[i][j]]++;
                if(a[edges[i][j]]>max){
                    max=a[edges[i][j]];
                    c=edges[i][j];
                }
            }
        }
        return c;
    }
}

or

  class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
            return edges[0][0];
        }
        else{
            return edges[0][1];
        }
    }
}
