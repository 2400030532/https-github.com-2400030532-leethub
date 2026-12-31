class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int n=grid.length;
        int[] rm=new int[n];
        int[] cm=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rm[i]=Math.max(rm[i],grid[i][j]);
                cm[j]=Math.max(cm[j],grid[i][j]);
            }
        }
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int mh=Math.min(rm[i],cm[j]);
                sum+=(mh-grid[i][j]);
            }
        }
        return sum;
    }
}