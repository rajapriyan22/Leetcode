class Solution {
    public int maximumProduct(int[] nums) {
        

        Arrays.sort(nums);
        int n=nums.length;
        int max1=Integer.MIN_VALUE;

        int max2=Integer.MIN_VALUE;
       return Math.max((nums[n-1]*nums[n-2]*nums[n-3]),nums[n-1]*nums[1]*nums[0]);
    }
}