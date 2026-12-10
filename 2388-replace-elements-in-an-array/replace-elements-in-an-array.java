class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer,Integer>m=new HashMap();
        for(int i=0;i<nums.length;i++){
                m.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            if(m.containsKey(op[i][0])){
                int index=m.get(op[i][0]);
                m.put(op[i][1],index);
                nums[index]=op[i][1];
            }
        }
        return nums;
    }
}