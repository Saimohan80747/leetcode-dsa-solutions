class Solution {
    int[] nge(int[] nums){
        int n=nums.length;
        int[] nge=new int[n];
        Stack<Integer> st=new Stack<>();
        st.push(n-1);
        nge[n-1]=n;
        int i=n-2;
        while(i>=0){
             while(!st.isEmpty() && nums[st.peek()]<=nums[i]) st.pop();
             if(st.isEmpty()) nge[i]=n;
             else nge[i]=st.peek();
             st.push(i);
             i--;
        }
        return nge;
    }
    int[] nse(int[] nums){
        int n=nums.length;
        int[] nge=new int[n];
        Stack<Integer> st=new Stack<>();
        st.push(n-1);
        nge[n-1]=n;
        int i=n-2;
        while(i>=0){
             while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
             if(st.isEmpty()) nge[i]=n;
             else nge[i]=st.peek();
             st.push(i);
             i--;
        }
        return nge;
    }
    int[] pse(int[] nums){
        int n=nums.length;
        int[] nge=new int[n];
        Stack<Integer> st=new Stack<>();
        st.push(0);
        nge[0]=-1;
        int i=1;
        while(i<n){
             while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
             if(st.isEmpty()) nge[i]=-1;
             else nge[i]=st.peek();
             st.push(i);
             i++;
        }
        return nge;
    }
     int[] pge(int[] nums){
        int n=nums.length;
        int[] nge=new int[n];
        Stack<Integer> st=new Stack<>();
        st.push(0);
        nge[0]=-1;
        int i=1;
        while(i<n){
             while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();
             if(st.isEmpty()) nge[i]=-1;
             else nge[i]=st.peek();
             st.push(i);
             i++;
        }
        return nge;
    }

    public long subArrayRanges(int[] nums) {
        long ans=0;
        int n=nums.length;
        int[] nge=nge(nums);
        int[] nse=nse(nums);
        int[] pge=pge(nums);
        int[] pse=pse(nums);
        long max=0,min=0;
        for(int i=0;i<n;i++){
            max+=(long)nums[i]*(i-pge[i])*(nge[i]-i);
            min+=(long)nums[i]*(i-pse[i])*(nse[i]-i);
        }   
        
        return max-min;
    }
}