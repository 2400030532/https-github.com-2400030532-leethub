class Solution {
    public int balancedStringSplit(String s) {
        int r=0,l=0,c=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='L'){
                l++;
            }else{
                r++;
            }
            if(l==r){
                c++;
            }
        }
        return c;
    }
}