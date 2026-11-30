class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int[][] dist = new int[m][n];

        for(int[] row : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);

        dist[0][0] = 0;
        pq.add(new int[]{0,0,0});

        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int effort = cur[0];
            int r = cur[1];
            int c = cur[2];

            if(r==m-1 && c==n-1){
                return effort;
            }

            if(effort>dist[r][c])
            continue;

            for(int i=0;i<4;i++){
                int nr = r+dr[i];
                int nc = c+dc[i];

                if(nr>=0 && nr<m&& nc>=0 && nc<n){
                    int distance = Math.abs(heights[r][c]-heights[nr][nc]);
                    int newEffort = Math.max(effort,distance);

                    if(newEffort<dist[nr][nc]){
                        dist[nr][nc] = newEffort;

                        pq.add(new int[]{newEffort,nr,nc});
                    }
                }
            }
        }

        return 0;
            }
}