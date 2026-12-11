class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int row=mat.length,col=mat[0].length;
        int idx=0;
        int [] arr=new int[row*col];
        for(int d=0;d<row+col-1;d++){
            List<Integer> lst=new ArrayList<>();
            for(int i=0;i<row;i++){
                for(int j=0;j<col;j++){
                    if(i+j==d){
                        lst.add(mat[i][j]);
                    }
                }
            }
            if(d%2==0){
                Collections.reverse(lst);
            }
            for(int num:lst){
                arr[idx++]=num;
            }
        }
        return arr;
    }
}