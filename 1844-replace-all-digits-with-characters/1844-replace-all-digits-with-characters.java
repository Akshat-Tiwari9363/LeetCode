class Solution {
    public String replaceDigits(String s) {
        int i,n;
        String r="";
        char a;
        for(i=0;i<s.length();i++){
            if(i%2==1){
                n=s.charAt(i)-'0';
                a=(char)(s.charAt(i-1)+n);
            }else{
                a=s.charAt(i);
            }
            r=r+a;
        }
        return r;
    }
}