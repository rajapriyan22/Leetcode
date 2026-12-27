class Solution {
    public boolean lemonadeChange(int[] bills) {
        
      int rem5=0,rem10=0,rem20=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                rem5++;
            }
            else if(bills[i]==10){
                if(rem5>0){
                        rem5--;
                }
                else{
                    return false;
                }
                rem10++;
            }
            else{
                if(rem5>0&&rem10>0){
                    rem5--;
                    rem10--;
                }
                else if(rem5>=3){
                    rem5-=3;
                }
                else {
                    return false;
                }
            }
        }
        return true;
    }
}