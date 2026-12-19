class Solution {
    HashMap<List<Integer>, Integer> dp = new HashMap<>();
    public int maxProfit(int[] prices) {
        return dfs(0, prices, true);
    }

    public int dfs(int i, int[] p, boolean buy) {
        if (i > p.length - 1 || i < 0) {
            return 0;
        }
        List<Integer> list = new ArrayList<>();
        list.add(i);
        if (buy)
            list.add(1);
        else
            list.add(0);
        if (dp.get(list) != null) {
            return dp.get(list);
        }

        if (buy) {
            int profit = dfs(i + 1, p, !buy) - p[i];
            int cool = dfs(i + 1, p, buy);
            dp.put(list, Math.max(profit, cool));
        } else {
            int sell = dfs(i + 2, p, !buy) + p[i];
            int cool = dfs(i + 1, p, buy);
            dp.put(list, Math.max(cool, sell));
        }

        return dp.get(list);
    }
}
