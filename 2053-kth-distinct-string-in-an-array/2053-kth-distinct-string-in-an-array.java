class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        Map<String,Integer>mp=new HashMap<>();
        List<String>l=new ArrayList<>();
        for(int i=0;i<n;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<n;i++){
            if(mp.get(arr[i])==1){
                l.add(arr[i]);
            }
        }
        if(l.size()<k){
            return "";
        }
        return l.get(k-1);
    }
}