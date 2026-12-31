class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int n=groupSizes.length;
        Map<Integer,ArrayList>mp=new HashMap<>();
        List<List<Integer>>l=new ArrayList<>();
        for(int i=0;i<n;i++){
            int gp=groupSizes[i];
            mp.putIfAbsent(gp,new ArrayList<>());
            mp.get(gp).add(i);
            if(mp.get(gp).size()==gp){
                l.add(new ArrayList<>(mp.get(gp)));
                mp.get(gp).clear();
            }
        }
        return l;
    }
}