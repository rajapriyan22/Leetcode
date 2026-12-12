class Solution {
    public char[][] rotateTheBox(char[][] box) {
        char[][] arr=new char[box[0].length][box.length];
        int m=box.length;
        int r=0;
        int c=arr.length-1;
        for(char[] ch:arr){
            Arrays.fill(ch,'.');
        }
        int n=box[0].length;
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
               if(box[i][j]=='#'){
                arr[c][r]='#';
                c--;
               }
               if(box[i][j]=='*'){
                arr[j][r]='*';
                c=j-1;
               }
            }
            c=n-1;

            r++;
        }
        return arr;
    }
}