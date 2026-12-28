class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] a=new int[n+1];
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v>0){
                a[Math.max(0,i-v)]++;
                a[Math.min(n,i+v+1)]--;
            }
        }
        Arrays.parallelPrefix(a,Integer::sum);
        int bulbs=0;
        for(int i=0;i<n;){
            if(a[i]>0){
                i++;
            }else{
                bulbs++;
                i+=3;
            }
        }
        return bulbs;
    }
}