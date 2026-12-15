class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0;
        int j=0;
        int ilen=word1.length();
        int jlen=word2.length();
        StringBuilder str=new StringBuilder();
        while(i<ilen || j<jlen){
            if(i<ilen){
                str.append(word1.charAt(i++));
            }
            if(j<jlen){
                str.append(word2.charAt(j++));
            }
        }
        return str.toString();
    }
}