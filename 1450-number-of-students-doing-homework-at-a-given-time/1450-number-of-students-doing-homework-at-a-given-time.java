class Solution {
    public int busyStudent(int[] s, int[] e, int t) {
        Deque<Integer>q=new ArrayDeque<>();
        Deque<Integer>dq=new ArrayDeque<>();
        for(int i:s){
            q.offer(i);
        }
        int count=0;
        for(int j:e){
            dq.offer(j);
        }
        int a,b;
        while(!q.isEmpty()&&!dq.isEmpty()){
            a=q.poll();
            b=dq.poll();
            System.out.println(a);
            System.out.println(b);
            if(t>=a&&t<=b){
                count++;
            }
        }
        return count;
    }
}