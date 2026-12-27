class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] a=new int[26];
        int n=ransomNote.length();
        int n2=magazine.length();
        if(n>n2){
            return false;
        }
        for(int i=0;i<n2;i++){
            char ch=magazine.charAt(i);
            a[ch-'a']++;
        }
        for(int i=0;i<n;i++){
            char ch=ransomNote.charAt(i);
            if(a[ch-'a']==0){
                return false;
            }
            a[ch-'a']--;
        }
        return true;

    }
}