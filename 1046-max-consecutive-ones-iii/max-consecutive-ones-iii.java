class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0;
        int j=0;
        int z_count=0;
        int o_count=0;
        int max=0;
        while(j<nums.length){
            if(z_count>k){
                max=Math.max(o_count+k,max);
                while(z_count>k){
                    if(nums[i]==1){
                        o_count--;
                    }
                    else{
                        z_count--;
                    }i++;
                }
            }
            else{
                if(nums[j]==1) o_count++;
                else z_count++;
                j++;
            }
        }
        if(z_count<=k){
            return Math.max(max,o_count+z_count);
        }
        return Math.max(max,o_count+k);
    }
}