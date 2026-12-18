class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Deque<Integer>q=new ArrayDeque<>();
        for(int i=0;i<tickets.length;i++){
            q.offer(i);
        }
        int m=tickets[k];
        int c=0;
        while(tickets[k]>0){
            int a=q.poll();
            tickets[a]--;
            if(tickets[a]>0){
            q.offer(a);
            }
            c++;
        }
        return c;
    }
}