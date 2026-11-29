class Solution {
    public int findContentChildren(int[] g, int[] s) {
       Arrays.sort(g);
       Arrays.sort(s);
       int i=0,j=0,n=g.length,m=s.length;
       while(i<n){
            while(j<m && s[j]<g[i]) j++;
            if(j==m) return i;
            i++;
       }
       return i;
    }
}