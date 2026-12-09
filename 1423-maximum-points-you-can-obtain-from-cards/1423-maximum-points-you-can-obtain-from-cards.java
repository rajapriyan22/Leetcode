class Solution {
    public int maxScore(int[] card, int k) {
        int start=0;
        int end=card.length-1;
        int ls=0,rs=0;
        for(int i=0;i<k;i++){
            ls+=card[i];
        }int max=ls;
        int sum=ls;
        System.out.println(max);
            for(int i=k-1;i>=0;i--){
              rs=rs+card[end--];
              ls=ls-card[i];
              sum=rs+ls;
               max=Math.max(max,sum);
              System.out.println(max);
        }
        return max;
    }
}