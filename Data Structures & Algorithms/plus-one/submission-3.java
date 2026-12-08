class Solution {
    public int[] plusOne(int[] digits) {
        List<Integer> res = new ArrayList<>();
        if (digits[digits.length - 1] + 1 < 10) {
            digits[digits.length - 1] = digits[digits.length - 1] + 1;
            return digits;
        }
        int carry = 0;
        int val = digits[digits.length - 1] + 1;
        if (val > 9) {
            carry = val / 10;
            val = val % 10;
        }
        res.addFirst(val);
        for (int i = digits.length - 2; i >= 0; i--) {
            val = digits[i] + carry;
            if (val > 9) {
                carry = val / 10;
                val = val % 10;
            } else {
                carry = 0;
            }
            res.addFirst(val);
        }
        if (carry != 0) {
            res.addFirst(carry);
        }
        int[] result = new int[res.size()];

        for (int i = 0; i < res.size(); i++) {
            result[i] = res.get(i);
        }
        return result;
    }
}
