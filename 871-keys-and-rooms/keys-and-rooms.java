class Solution {
    Set<Integer>set=new HashSet();
    void dfs(Set<Integer>set,List<List<Integer>> rooms,List<Integer>list){
        for(int i:list){
            if(!set.contains(i)) {
                set.add(i);
                dfs(set,rooms,rooms.get(i));
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
     set.add(0);
     dfs(set,rooms,rooms.get(0)); 
     if(set.size()==rooms.size()){
        return true;
     }  
     else return false;
    }
}