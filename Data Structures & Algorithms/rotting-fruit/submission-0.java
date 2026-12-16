class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int fresh = 0;
        int min = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int row = 0;row< rows;row++){
            for(int col=0;col<cols;col++){
                if(grid[row][col] == 2){
                    q.offer(new int[]{row, col});
                }else if(grid[row][col] == 1){
                    fresh++;
                }
            }
        }
        int[] dRow = {-1,1,0,0};
        int[] dCol = {0,0,-1,1};

       while(!q.isEmpty() && fresh > 0){
        int levelSize = q.size();

        for(int count=0;count<levelSize;count++){
            int[] cell = q.poll();
            int row = cell[0];
            int col =cell[1];

            for(int dir=0;dir<4;dir++){
                int nextRow = row + dRow[dir];
                int nextCol = col + dCol[dir];


                if (nextRow >= 0 && nextCol >= 0 && nextRow < rows && nextCol < cols && grid[nextRow][nextCol] == 1) {
    grid[nextRow][nextCol] = 2;
    fresh--;
    q.offer(new int[]{nextRow, nextCol});
}
            }
        }
        min++;
       }
       if(fresh > 0){
        return -1;
       }
       return min;
    }
}
