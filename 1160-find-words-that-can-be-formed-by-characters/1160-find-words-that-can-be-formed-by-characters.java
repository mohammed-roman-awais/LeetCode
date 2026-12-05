
class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];
        for (char c : chars.toCharArray()) freq[c - 'a']++;
        int ans = 0;
        for (String word : words) {
            int[] temp = freq.clone();
            boolean flag = true;
            for (char c : word.toCharArray()) {
                if (temp[c - 'a'] == 0) {
                    flag = false;
                    break;
                }
                temp[c - 'a']--;
            }
            if (flag) ans += word.length();
        }
        return ans;
    }
}
