class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pref=new long[n];
        pref[0]=nums[0];
        for(int i=1;i<n;i++) pref[i]=pref[i-1]+nums[i];
        int min=Integer.MAX_VALUE;
        int idx=-1;
        for(int i=0;i<n-1;i++){
            int diff=Math.abs((int)(pref[i]/(i+1))-(int)((pref[n-1]-pref[i])/(n-i-1)));
            if(min>diff){
                min=diff;
                idx=i;
            }
        }
        if(min>pref[n-1]/n) idx=n-1;
        return idx;

    }
}