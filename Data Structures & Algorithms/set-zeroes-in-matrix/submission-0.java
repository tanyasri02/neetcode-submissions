class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[] top = new int[n];
        int[] bottom = new int[m];
        Arrays.fill(top, 1);
        Arrays.fill(bottom, 1);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] == 0){
                    top[i] = 0;
                    bottom[j] = 0;
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(top[i] == 0 || bottom[j] == 0){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
