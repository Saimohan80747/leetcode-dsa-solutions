class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int shift=(i==n-1)?-1:s.charAt(i+1)-'0';
            sb.append(s.charAt(i));
            if(shift>=0 && shift<=9) sb.append((char)(s.charAt(i++)+shift));
        }
        return sb.toString();
    }
}