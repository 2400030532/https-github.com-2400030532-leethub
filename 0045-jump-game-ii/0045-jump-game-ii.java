class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        if(n<=1){
            return 0;
        }
        int curr=0,jumps=0,maxreach=0;
        for(int i=0;i<n;i++){
            maxreach=Math.max(maxreach,nums[i]+i);
            if(i==curr){
                jumps++;
                curr=maxreach;
            }
            if(curr>=n-1){
                break;
            }
        }
        return jumps;
    }
}