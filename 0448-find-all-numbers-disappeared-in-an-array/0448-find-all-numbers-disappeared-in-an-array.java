class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer>ll=new ArrayList<>();
        Map<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(i+1,1);
        }
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer>en:mp.entrySet()){
            int key=en.getKey();
            int val=en.getValue();
            if(val==1){
                ll.add(key);
            }
        }
        return ll;
    }
}