class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] o:operations){
            int idx=map.get(o[0]);
            map.remove(o[0]);
            map.put(o[1],idx);
            nums[idx]=o[1];
        }
        return nums;
    }
}