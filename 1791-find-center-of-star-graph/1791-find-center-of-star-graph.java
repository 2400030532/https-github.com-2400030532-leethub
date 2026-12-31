class Solution {
    public int findCenter(int[][] edges) {
     Map<Integer,Integer>mp=new HashMap<>();
       int m=edges.length;
       int n=edges[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mp.put(edges[i][j],mp.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(Map.Entry<Integer,Integer>en:mp.entrySet()){
            int key=en.getKey();
            int val=en.getValue();
            if(val==m){
                return key;
            }
        }
        return 0;
    }
}