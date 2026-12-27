class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer>max=new ArrayDeque<>();
        Deque <Integer>min=new ArrayDeque<>();

          int left=0;
          int maxx=0;
        for(int i=0;i<nums.length;i++){
            

            while(!max.isEmpty()&&nums[i]>nums[max.peekLast()]){
                max.pollLast();
            }
            max.offerLast(i);
            while(!min.isEmpty()&&nums[i]<nums[min.peekLast()]){
                min.pollLast();
            }
            min.offerLast(i);
            while(nums[max.peekFirst()]-nums[min.peekFirst()]>limit){
                 if(max.peekFirst()==left){
                    max.pollFirst();
                 }
                 if(min.peekFirst()==left){
                    min.pollFirst();
                 }
                 left++;
            }
            maxx=Math.max(maxx,i-left+1);
        }
        return maxx;
    }
}