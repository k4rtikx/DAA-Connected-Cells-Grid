import java.util.*;

public class Solution {

    static int[][] grid;
    static boolean[][] visited;
    static int rows, cols;

    // 8 possible directions (horizontal, vertical, diagonal)
    static int[] dx = {-1,-1,-1,0,0,1,1,1};
    static int[] dy = {-1,0,1,-1,1,-1,0,1};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        rows = sc.nextInt();
        cols = sc.nextInt();

        grid = new int[rows][cols];
        visited = new boolean[rows][cols];

        // input matrix
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                grid[i][j] = sc.nextInt();
            }
        }

        int maxRegion = 0;

        // traverse entire matrix
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){

                if(grid[i][j] == 1 && !visited[i][j]){
                    int size = dfs(i, j);
                    maxRegion = Math.max(maxRegion, size);
                }

            }
        }

        System.out.println(maxRegion);

        sc.close();
    }

    // DFS to calculate region size
    static int dfs(int r, int c){

        visited[r][c] = true;
        int count = 1;

        for(int i = 0; i < 8; i++){

            int newRow = r + dx[i];
            int newCol = c + dy[i];

            if(newRow >= 0 && newRow < rows &&
               newCol >= 0 && newCol < cols &&
               grid[newRow][newCol] == 1 &&
               !visited[newRow][newCol]){

                count += dfs(newRow, newCol);
            }
        }

        return count;
    }
}


// input  --
// 4
// 4
// 1 1 0 0
// 0 1 1 0
// 0 0 1 0
// 1 0 0 0

// output --
// 5