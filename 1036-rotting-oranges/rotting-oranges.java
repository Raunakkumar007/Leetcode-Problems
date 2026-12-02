class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
                if(grid[i][j] == 1){
                    count++;
                }
            }
        }
        if(count == 0){
            return 0;
        }
        int time = 0;
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] p = q.poll();
                int r = p[0];
                int c = p[1];
                for(int j=0;j<4;j++){
                    int x = r + dir[j][0];
                    int y = c + dir[j][1];
                    if(x<0 || y<0 || x>=n || y>=m || grid[x][y] != 1){
                        continue;
                    }
                    grid[x][y] = 2;
                    count--;
                    q.add(new int[]{x,y});
                }
            }
            time++;
        }
        if(count == 0){
            return time-1;
        }
        return -1;
    }
}