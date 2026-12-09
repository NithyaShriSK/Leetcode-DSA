class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer>st=new Stack();
        int[] res=new int[temperatures.length];
        for(int i=temperatures.length-1;i>=0;i--){
            if(!st.isEmpty()){
                while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){
                    st.pop();
                }
                if(!st.isEmpty()){
                    res[i]=st.peek()-i;
                    System.out.println(res[i]);
                }
                st.push(i);
            }
            else{
                st.push(i);
                res[i]=0;
            }
        }return res;
    }
}