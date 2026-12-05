class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(!st.isEmpty()){
                char p=st.peek();
                if(c=='z' && p=='a' || c=='a' && p=='z' || c==p+1 || p==c+1) st.pop();
                else st.push(c);
            }else st.push(c);
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()) sb.append(st.pop());
        return sb.reverse().toString();
    }
}