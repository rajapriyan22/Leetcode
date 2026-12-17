class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int k) {
       List<List<Integer>> result=new ArrayList<>();
        List<Integer> current =new ArrayList<>();
        return sum(0,nums,k,current ,result);

    }
    public  List<List<Integer>> sum(int i,int[] nums,int k,List<Integer> current,List<List<Integer>>result){
        if(k==0){
            result.add(new ArrayList<>(current));
            return result;
        }
        if(i==nums.length){
            return result;
        }
       //pick
       if(nums[i]<=k){
        current.add(nums[i]);
           sum(i,nums,k-nums[i],current,result);
           current.remove(current.size()-1);
       }
       sum(i+1,nums,k,current,result);
    return result;
    }
}