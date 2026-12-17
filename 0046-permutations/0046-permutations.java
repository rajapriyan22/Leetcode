class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> curr=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        int [] arr=new int[nums.length];
        solve(0,nums,curr,result,arr);
        return result;
    }
    
    public void solve(int l,int[] nums,List<Integer> curr,List<List<Integer>> result,int[] arr)
    {
        if(l==nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(arr[i]==1){
                continue;
            }
            arr[i]=1;
            curr.add(nums[i]);
            solve(l+1,nums,curr,result,arr);
            curr.remove(curr.size()-1);
            arr[i]=0;
        }

    }
}