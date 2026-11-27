class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> freq = new HashMap<>();

        if (hand.length % groupSize != 0) {
            // System.out.println(hand.length);

            return false;
        }

        for (int i : hand) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int key : freq.keySet()) {
            minHeap.offer(key);
        }

        while (!minHeap.isEmpty()) {
            int min = minHeap.peek();

            for (int i = min; i < min + groupSize; i++) {
                if (!freq.containsKey(i)) {
                    return false;
                }
                freq.put(i, freq.get(i) - 1);
                if (freq.get(i) == 0) {
                    if (i != minHeap.peek()) {
                        return false;
                    }
                    minHeap.poll();
                }
            }
        }
        return true;
    }
}
