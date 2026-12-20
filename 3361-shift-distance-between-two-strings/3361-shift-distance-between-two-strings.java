class Solution {
    public long shiftDistance(String s, String t, int[] nextCost, int[] previousCost) {
        long ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int a = s.charAt(i) - 'a';
            int b = t.charAt(i) - 'a';
            long next = 0;
            long prev = 0;
            int j = a;
            while (j != b) {
                next += nextCost[j];
                j = (j + 1) % 26;
            }
            j = a;
            while (j != b) {
                prev += previousCost[j];
                j = (j + 25) % 26;
            }
            ans += Math.min(next, prev);
        }
        return ans;
    }
}