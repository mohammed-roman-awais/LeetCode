class Solution {
    public int maxDifference(String s) {
        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
        }
        int maxOdd = 0;
        int minEven = Integer.MAX_VALUE;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                if(freq[i] % 2 == 1){
                    maxOdd = Math.max(maxOdd, freq[i]);
                }else{
                    minEven = Math.min(minEven, freq[i]);
                }
            }
        }
        return maxOdd - minEven;
    }
}