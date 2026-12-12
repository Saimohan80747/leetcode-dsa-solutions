class Solution {
    public long maxProduct(int[] nums) {
        int max=0,sec_max=0,min=0,sec_min=0;
        for(int num:nums){
            if(num>0){
                if(num>max){
                    sec_max=max;
                    max=num;
                }else if(num>sec_max){
                    sec_max=num;
                }
            }else{
                if(num<min){
                    sec_min=min;
                    min=num;
                }else if(num<sec_min){
                    sec_min=num;
                }
            }
        }
        return (long)1e5*Math.max(-(long)max*min,Math.max((long)max*sec_max,(long)min*sec_min));
    }
}