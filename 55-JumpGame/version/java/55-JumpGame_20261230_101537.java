// Last updated: 12/30/2026, 10:15:37 AM
1class Solution {
2    public boolean canJump(int[] nums) {
3        int maxreach=0;
4        for(int i=0;i<=nums.length-1;i++){
5            if(i>maxreach){
6                return false;
7            }
8            maxreach=Math.max(maxreach,i+nums[i]);
9        }
10        return true;
11    }
12}