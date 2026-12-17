class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        int n = queries.length;

        int[][] q= new int[n][2];

        for(int i=0;i<n;i++){
            q[i][0] = queries[i];
            q[i][1] = i;
        }

        Arrays.sort(q, (a,b) -> a[0]-b[0]);

        int[] ans = new int[n];
        int j = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);

        for(int i=0;i<n;i++){
            int curr = q[i][0];
            int ind = q[i][1];

            while(j<intervals.length && intervals[j][0] <= curr){
                int left = intervals[j][0];
                int right = intervals[j][1];

                int len = right-left+1;

                pq.add(new int[]{len, right});
                j++;
            }

            while(!pq.isEmpty() && pq.peek()[1] < curr)
                pq.poll();

            if(pq.isEmpty())
                ans[ind] = -1;
            else
                ans[ind] = pq.peek()[0];
        }
        return ans;
    }
}
