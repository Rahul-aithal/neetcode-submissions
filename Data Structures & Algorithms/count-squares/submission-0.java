class CountSquares {
    List<List<Integer>> cords;
    Map<List<Integer>, Integer> cordCount;
    public CountSquares() {
        cords = new ArrayList<>();
        cordCount = new HashMap<>();
    }

    public void add(int[] point) {
        List<Integer> p = Arrays.asList(point[0], point[1]);
        cords.add(p);
        cordCount.put(p, cordCount.getOrDefault(p, 0) + 1);
    }

    public int count(int[] point) {
        int res = 0;
        int x = point[0], y = point[1];
        for (List<Integer> cord : cords) {
            int lx = cord.get(0);
            int ly = cord.get(1);
            if (!(Math.abs(lx - x) == Math.abs(ly - y)) || (x == lx && y == ly)) {
                continue;
            }
            res += cordCount.getOrDefault(Arrays.asList(x, ly), 0)
                * cordCount.getOrDefault(Arrays.asList(lx, y), 0);
        }
        return res;
    }
}
