class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[] res = new int[queries.length];
        Arrays.fill(res, -1);
        int[] queries1 = queries.clone();
        Arrays.sort(queries1);
        HashMap<Integer, Integer> map = new HashMap<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int i = 0;
        for (int q : queries1) {
            while (intervals.length > i && intervals[i][0] <= q) {
                heap.offer(new int[] {intervals[i][1] - intervals[i][0] + 1, intervals[i][1]});
                i++;
            }
            while (!heap.isEmpty() && q > heap.peek()[1]) {
                heap.poll();
            }
            if (!heap.isEmpty()) {
                map.put(q, heap.peek()[0]);
            } else {
                map.put(q,  -1);
            }
        }
        for (int q = 0; q < queries.length; q++) {
            res[q] = map.get(queries[q]);
        }
        return res;
    }
}
