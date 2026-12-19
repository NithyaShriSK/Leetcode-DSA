class Solution {
    void recur(int start,int n,int k,List<Integer> curr,List<List<Integer>> res){
        if(curr.size()==k){
            res.add(new ArrayList(curr));
            return;
        }
        for(int i=start;i<=n;i++){
            //List<Integer>curr=new ArrayList();
            curr.add(i);
            recur(i+1,n,k,curr,res);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>>res=new ArrayList();
        recur(1,n,k,new ArrayList(),res);
        return res;
    }
}