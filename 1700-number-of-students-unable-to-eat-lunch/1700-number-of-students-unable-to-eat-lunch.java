class Solution {
    public int countStudents(int[] students, int[] sand) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int i:students){
            q.offer(i);
        }int i=0;
        int count=0;
        while(!q.isEmpty()&&count<q.size()){
            int s=q.poll();
            if(s==sand[i]){
                i++;
                count=0;
            }else{
                q.offer(s);
                count++;
            }
        }
        return q.size();
    }
}