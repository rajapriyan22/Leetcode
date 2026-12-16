class Solution {
    public int splitArray(int[] nums, int k) {
        int max=0,sum=0;
        for(int i:nums){
            if(i>max){
                max=i;  
            }
            sum+=i;
        }
        int add=0;
        int low=max,high=sum;

        int seq=1;
        int ans=high;
        while(low<=high){
          int mid=low+(high-low)/2;
            add=0;
            seq=1;
            for(int i=0;i<nums.length;i++){
                add+=nums[i];
                if(add>mid){
                   seq++;
                   add=nums[i];
                }
            }
            if(seq<=k){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;

    }
}