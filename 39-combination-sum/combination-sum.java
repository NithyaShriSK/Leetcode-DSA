class Solution {
    Set<List<Integer>>res=new HashSet();
    void recur(List<Integer> li,int i,int[] candidates,int target,int sum){
        if(sum>target){
                return;
        }
        else if(sum==target){
            res.add(new ArrayList<>(li));
            return;
        }
        int n=candidates.length;
        for(int j=i;j<n;j++){
                li.add(candidates[j]);
                recur(li,j,candidates,target,sum+candidates[j]);
                li.remove(li.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer>li=new ArrayList();
        int sum=0;
        int n=candidates.length;
        recur(li,0,candidates,target,sum);
        List<List<Integer>> list=new ArrayList<>(res);
        return list;
    }
}