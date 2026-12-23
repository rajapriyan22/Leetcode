class Solution {
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        
        Arrays.sort(tasks);
        Arrays.sort(workers);
       int low=0;
       int right=Math.min(tasks.length,workers.length);
       while(low<right){
        
          int mid=low+(right-low+1)/2;
          if(assign(tasks,workers,pills,strength,mid)){
            low=mid;
            
          }
          else{
            right=mid-1;
          }
       }
       return low;
    }
    public boolean assign(int[] tasks,int[] workers,int pills,int strength,int k){
        int j=workers.length-1;
        Deque<Integer>q=new ArrayDeque<>();
        for(int i=k-1;i>=0;i--){

            while(j>=workers.length-k&&workers[j]+strength>=tasks[i]){
                      q.addLast(workers[j]);
                      j--;
            }
            if (q.isEmpty()) {
    return false;
}
            if(q.peekFirst()>=tasks[i]){
                q.pollFirst();
            }else{

                if(pills==0){
                    return false;
                }
                pills--;
                q.pollLast();
            }
        }
        return true;
    }

}