class Solution {
    public String removeStars(String s) {
        StringBuilder str=new StringBuilder();
        Stack<Character>st=new Stack();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='*'){
                st.push(s.charAt(i));
            }
            else{
                if(!st.empty()){
                    st.pop();
                }
            }
        }
        while(!st.empty()){
            str.append(st.pop());
        }
        return str.reverse().toString();
    }
}