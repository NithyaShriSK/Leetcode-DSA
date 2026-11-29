class Solution {
    public int[] singleNumber(int[] nums) {
        Map<Integer,Integer> m=new HashMap();
        for(int i=0;i<nums.length;i++){
            if(m.containsKey(nums[i])){
                m.remove(nums[i]);
            }
            else{
                m.put(nums[i],0);
            }
        }
        int[] res=new int[m.size()];
        int k=0;
        for(int i:m.keySet()){
            res[k++]=i;
        }return res;
    }
}