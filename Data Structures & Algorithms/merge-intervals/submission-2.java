class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int[] iv : intervals) {
            minHeap.offer(iv);
        }

        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            if (minHeap.isEmpty()) {
                res.add(top);
                break;
            }
            int[] next = minHeap.peek();
            if (next[0] <= top[1]) {
                minHeap.poll();
                top[0] = Math.min(next[0], top[0]);
                top[1] = Math.max(next[1], top[1]);
                minHeap.offer(top);
            } else {
                res.add(top);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}
