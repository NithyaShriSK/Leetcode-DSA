class Solution {
    public int compress(char[] chars) {
        if(chars.length<=1){
            return chars.length;
        }
        int i=0;
        int j=i+1;
        int count=1;
        while(j<chars.length){
            if(chars[i]==chars[j]){
                j++;
                count++;
            }
            else{
                i++;
                if(count>1){
                String str=Integer.toString(count);
                for(int k=0;k<str.length();k++){
                    chars[i++]=str.charAt(k);
                }}
                chars[i]=chars[j];
                count=1;
                j++;
            }
        }
        if(count>1){
            i++;
            String str=Integer.toString(count);
            for(int k=0;k<str.length();k++){
                chars[i++]=str.charAt(k);
            }
        }
        else{i++;}
            return i;
    }
}