class Solution {
    public int longestSubarray(int[] nums) {
        int i=0;
        int j=0;
        int o_count=0;
        int z_count=0;
        int max=0;
        while(j<nums.length){
            if(z_count>1){
                max=Math.max(max,o_count);
                while(z_count>1){
                    if(nums[i]==1){
                        o_count--;
                    }
                    else{
                        z_count--;
                    }
                    i++;
                }
            }
            else{
                if(nums[j]==1){
                    o_count++;
                }
                else{
                    z_count++;
                }
                j++;
            }
        }
        if(o_count==nums.length){
            return nums.length-1;
        }
        else{
            return Math.max(max,o_count);
        }
    }
}