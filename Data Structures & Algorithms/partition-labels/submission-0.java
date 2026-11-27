class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character, Integer> lastIdx = new HashMap<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            lastIdx.put(s.charAt(i), i);
        }
        int size = 0, end = 0;
        List<Integer> op = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) {
            if (end < lastIdx.get(s.charAt(i))) {
                end = lastIdx.get(s.charAt(i));
            }
            size++;
            if (end == i) {
                op.add(size);
                size = 0;
            }
        }
        return op;
    }
}
