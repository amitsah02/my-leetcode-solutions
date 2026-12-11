class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int sum = 0;

    for(int i =0; i<n; i++){
        // primary diagonal Sum 
        sum += mat[i][i];

       // secondary diagonal sum 
        if(i != n-1-i){
            sum += mat[i][n-1-i];
        }
    }
       return sum; 
    }
}