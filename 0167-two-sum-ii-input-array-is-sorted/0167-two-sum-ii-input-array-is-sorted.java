class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n1=0,n2=nums.length-1;
        
        while(n1<n2){
            if(nums[n1]+nums[n2]==target){
                return new int[]{n1+1,n2+1};
            }else if(nums[n1]+nums[n2]<target){
                n1++;
            }
            else{
                n2--;
            }
        }
        return new int[]{};
    }
}