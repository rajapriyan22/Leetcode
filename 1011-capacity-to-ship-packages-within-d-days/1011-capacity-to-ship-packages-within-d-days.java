class Solution {
    public int shipWithinDays(int[] nums, int k) {
        int sum=0,max=0;
        for(int i=0;i<nums.length;i++){
            if(max<nums[i]){
                max=nums[i];
            
            }
            sum+=nums[i];
        }
        int add=0;
        int c=1;
    int low=max,high=sum;
        while(low<=high){
           int mid=low+(high-low)/2;
           add=0;
           c=1;
           for(int i=0;i<nums.length;i++){
            add=add+nums[i];
            if(add>mid){
                c++;
                add=nums[i];
            }
           }
           if(c<=k){
            high=mid-1;
           }else{
            low=mid+1;
           }
        }
        return low;
    }
}