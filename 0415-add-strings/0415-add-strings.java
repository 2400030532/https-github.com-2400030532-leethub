class Solution {
    public String addStrings(String num1, String num2) {
       int c1=num1.length()-1;
       int c2=num2.length()-1;
       int carry=0;
       
       StringBuilder sb=new StringBuilder();
       while(c1>=0 || c2>=0 || carry>0){
        int n1=0,n2=0;
        if(c1>=0){
            n1=num1.charAt(c1)-'0';
            c1--;
        }
        if(c2>=0){
            n2=num2.charAt(c2)-'0';
            c2--;
        }
            int sum=n1+n2+carry;
            sb.append(sum%10);
            carry=sum/10;
           
       }
       return sb.reverse().toString();
    }
}