class Solution {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n=nums.length;
        int[] prefix=new int[n];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1];
            if(nums[i]%2==nums[i-1]%2){
                prefix[i]++;
            }
        }
        boolean[] ans=new boolean[queries.length];
        for(int i=0;i<queries.length;i++){
            int l=queries[i][0];
            int r=queries[i][1];
            ans[i]=(prefix[r]-prefix[l]==0);
        }
        return ans;
    }
}