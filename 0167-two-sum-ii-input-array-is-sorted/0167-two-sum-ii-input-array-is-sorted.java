class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int n2=target-nums[i];
            if(map.containsKey(n2)){
                int[] arr=new int[]{map.get(n2)+1,i+1};
                Arrays.sort(arr);
                return arr;
            }
            map.put(nums[i],i);
            
        }
        return new int[]{};
    }
}