class Solution {
   
    public int lengthOfLIS(int[] nums) {
        if(nums.length==1)return 1;
        int[] dp =new int[nums.length];
        dp[0]=1;
        int max=0;
        for(int i=1;i<nums.length;i++){
                    dp[i]=1;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    dp[i]=Math.max(1+dp[j],dp[i]);
                }
            }
            max=Math.max(dp[i],max);
        }
        return max;
    }
}