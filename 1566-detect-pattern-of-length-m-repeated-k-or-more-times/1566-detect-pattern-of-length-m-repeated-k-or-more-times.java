class Solution {
    public boolean containsPattern(int[] arr, int m, int k) {
        for (int i = 0; i <= arr.length - m * k; i++) {
            int j = 0;
            while (j < m * k && arr[i + j] == arr[i + j % m]) {
                j++;
            }
            if (j == m * k) return true;
        }
        return false;
    }
}