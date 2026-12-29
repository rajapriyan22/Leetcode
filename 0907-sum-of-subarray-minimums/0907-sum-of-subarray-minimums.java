class Solution {
    public int sumSubarrayMins(int[] arr) {
         long MOD = 1000000007;
    int n=arr.length;
         int[] prev=new int[n];
         int[] next=new int[n];
      Stack<Integer>s=new Stack<>();
         for(int i=0;i<n;i++){
               
               while(!s.isEmpty()&&arr[s.peek()]>arr[i]){
                s.pop();
               }
               if(s.isEmpty()){
                prev[i]=-1;

               }
               else{
                prev[i]=s.peek();
               }
               s.push(i);
         }
         s.clear();
         for(int i=n-1;i>=0;i--){
               
               while(!s.isEmpty()&&arr[s.peek()]>=arr[i]){
                s.pop();
               }
               if(s.isEmpty()){
                next[i]=n;

               }
               else{
                next[i]=s.peek();
               }
               s.push(i);
         }

 long c=0;
 long ans=0;
         for(int i=0;i<n;i++){
              long left=i-prev[i];
              long right=next[i]-i;
              c=left*right*arr[i];
              ans=(ans+c)%MOD;
         }
         return (int)ans;
    }
}