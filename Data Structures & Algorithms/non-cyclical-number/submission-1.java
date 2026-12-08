class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        int sum = 0;
        if (n == 1)
            return true;
        while (sum != 1) {
            while (n != 0) {
                int last = n % 10;
                sum += last * last;
                // System.out.println(sum);

                n = n / 10;
            }

            if (sum != 1) {
                if (set.contains(sum))
                    return false;
                set.add(sum);
                n = sum;
                sum = 0;
            }
        }
        return true;
    }
}
