class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> set = new HashSet<>();
        for(String s : banned) set.add(s);
        String[] words = paragraph.toLowerCase().split("[!?',;. ]+");
        Map<String, Integer> map = new HashMap<>();
        String ans = "";
        int max = 0;
        for(String s : words) {
            if(set.contains(s)) continue;
            int count = map.getOrDefault(s, 0) + 1;
            map.put(s, count);
            if(count > max) {
                max = count;
                ans = s;
            }
        }
        return ans;
    }
}