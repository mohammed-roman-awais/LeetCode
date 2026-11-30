class Solution{
    public int[] findXSum(int[] nums,int k,int x){
        int n=nums.length;
        int[] ans=new int[n-k+1];
        for(int i=0;i<=n-k;i++){
            int[] f=new int[51];
            for(int j=i;j<i+k;j++)f[nums[j]]++;
            Integer[] a=new Integer[51];
            int c=0;
            for(int v=1;v<=50;v++)if(f[v]>0)a[c++]=v;
            for(int p=0;p<c-1;p++)for(int q=p+1;q<c;q++)if(f[a[p]]<f[a[q]]||(f[a[p]]==f[a[q]]&&a[p]<a[q])){
                int t=a[p];a[p]=a[q];a[q]=t;
            }
            for(int j=0;j<Math.min(x,c);j++)ans[i]+=a[j]*f[a[j]];
        }
        return ans;
    }
}