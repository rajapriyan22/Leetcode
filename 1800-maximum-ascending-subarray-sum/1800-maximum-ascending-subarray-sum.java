class Solution {
    public int maxAscendingSum(int[] nums) {
        Stack<Integer>s=new Stack<>();
  int sum=nums[0];
  int max=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i]){
             sum+=nums[i];
            
            }
            
            else{
 max=Math.max(sum,max);
                
                sum=nums[i];
            }
            
            System.out.print(sum+" ");
        }max=Math.max(sum,max);
                
         return max;
}
    }
   