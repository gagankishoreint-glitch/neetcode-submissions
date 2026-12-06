class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1+str2).equals(str2+str1)){
            return "";
        }
        int x =gcd(str1.length(),str2.length());
        return str1.substring(0,x);
    }
    private int gcd(int s, int t){
        return t == 0 ? s :gcd(t,s%t);
    }
}