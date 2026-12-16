class Solution {
    Set<List<Integer>>res=new HashSet();
    void recur(List<Integer> li,int i,int[] candidates,int target,int sum){
        if(sum>target){
                return;
        }
        else if(sum==target){
            //System.out.println("SUM: " + sum + " LIST: " + li);
            res.add(new ArrayList<>(li));
            return;
        }
        int n=candidates.length;
        for(int j=i;j<n;j++){
            if(j>i && candidates[j]==candidates[j-1]){
                continue;
            }
                li.add(candidates[j]);
                recur(li,j+1,candidates,target,sum+candidates[j]);
                li.remove(li.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res.clear();
        List<Integer>li=new ArrayList();
        int sum=0;
        int n=candidates.length;
        Arrays.sort(candidates);
        recur(li,0,candidates,target,sum);
        List<List<Integer>> list=new ArrayList<>(res);
        return list;
    }
}