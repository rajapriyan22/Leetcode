class Solution {
    public int minOperations(int[] nums) {
        
        Deque<Integer>q=new ArrayDeque<>();
        for(int i:nums){
            q.offer(i);
        }
        int sum=0;
        for(int i=1;i<nums.length;i++){
        if(nums[i]<=nums[i-1]){
            
            sum=sum+(nums[i-1]+1-nums[i]);
            nums[i]=nums[i-1]+1;
        }
        }
        return sum;
    }
}