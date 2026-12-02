class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Queue<int[]> que = new ArrayDeque<>();
        int[][] dir = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int[][] res = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(mat[i][j] == 0){
                    res[i][j] = 0;
                    que.add(new int[]{i, j});
                }else{
                    res[i][j] = -1;
                }
            }
        }
        while(!que.isEmpty()){
            int[] cell = que.poll();
            int i = cell[0];
            int j = cell[1];
            for(int[] d : dir){
                int ni = i + d[0];
                int nj = j + d[1];
                if(ni >= 0 && ni < m && nj >= 0 && nj < n && res[ni][nj] == -1){
                    res[ni][nj] = res[i][j] + 1;
                    que.add(new int[] {ni, nj});
                }
            }
        }
        return res;
    }
}