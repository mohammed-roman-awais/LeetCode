class Solution {
    public int[] circularGameLosers(int n, int k) {
        boolean[] visited = new boolean[n];
        int pos = 0;
        int i = 1;
        while (!visited[pos]) {
            visited[pos] = true;
            pos = (pos + i * k) % n;
            i++;
        }
        int count = 0;
        for (int j = 0; j < n; j++) {
            if (!visited[j]) count++;
        }
        int[] ans = new int[count];
        int index = 0;
        for (int j = 0; j < n; j++) {
            if (!visited[j]) ans[index++] = j + 1;
        }
        return ans;
    }
}