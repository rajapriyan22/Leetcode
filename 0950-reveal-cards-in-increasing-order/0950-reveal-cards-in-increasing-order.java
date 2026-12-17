class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Deque<Integer>q=new ArrayDeque<>();
        Deque<Integer>dq=new ArrayDeque<>();
        int [] arr=new int[deck.length];
        Arrays.sort(deck);
        for(int i=0;i<deck.length;i++){
            q.offer(i);
        }
       for(int i=0;i<deck.length;i++){
          int index=q.poll();
          arr[index]=deck[i];
          if(!q.isEmpty()){
            int j=q.poll();
            q.offer(j);
          }
       }
       return arr;
    }
}