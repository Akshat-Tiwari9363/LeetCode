class Solution {
    public boolean isPrefixString(String s, String[] w) {
        String c="";
        for(String i : w){
            c=c+i;
            System.out.println(c);
            if(s.equals(c)) return true;
            if(c.length()>=s.length()) return false;
        }
        return false;
    }
}