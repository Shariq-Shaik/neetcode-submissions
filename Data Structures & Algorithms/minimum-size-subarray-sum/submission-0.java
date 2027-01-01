class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int sum = 0;
        int idx = 0;
        for(int i = 0;i<nums.length;i++){
            sum+=nums[i];

            while(sum>=target){
                int cnt = i-idx+1;
                min = Math.min(min,cnt);
                sum = sum - nums[idx];
                idx++;
            }
        }
        if(min == Integer.MAX_VALUE){
            return 0;
        }
        return min;
    }
}