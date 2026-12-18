class Solution {
    Set<List<Integer>> set=new HashSet();
    void recur(int k,int n,int i,int j,int depth,int sum,List<Integer> li){
        if(depth==k){
            if(sum==n){
                set.add(new ArrayList<>(li));
            }
            return;
        }
        else{
            for(int start=i;start<=j;start++){
                li.add(start);
                recur(k,n,start+1,j,depth+1,sum+start,li);
                li.remove(li.size()-1);
            }
           
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> li=new ArrayList();
        recur(k,n,1,9,0,0,li);
        //System.out.print(set);
        List<List<Integer>> res=new ArrayList(set);

        return res;
    }
}