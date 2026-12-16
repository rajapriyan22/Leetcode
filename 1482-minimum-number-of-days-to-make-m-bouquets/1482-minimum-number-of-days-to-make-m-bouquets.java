class Solution {
    public int minDays(int[] day, int m, int k) {
        System.out.println(day.length);
        if(day.length<(long)m*k){
            return -1;
        }
        int min=Integer.MAX_VALUE;
        int max=0;
        for(int i=0;i<day.length;i++){
            if(day[i]>max){
                max=day[i];
            }
            if(day[i]<min){
                min=day[i];
            }
        }
        int low=min;
        int high=max;
        int count=0;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            count=0;
            ans=0;
            for(int i=0;i<day.length;i++){
                if(day[i]<=mid){
                    
                    count++;
                    if(count==k){
                        ans++;
                        count=0;
                    }
                }
                else{
                    count=0;
                }
            }
            if(ans<m){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }          
         return low;
    }
}