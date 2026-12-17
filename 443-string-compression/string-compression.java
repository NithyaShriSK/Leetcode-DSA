class Solution {
    public int compress(char[] chars) {
        int i=0;
        int j=1;
        int count=1;
        //StringBuilder str=new StringBuilder();
        while(j<chars.length){
            if(chars[i]==chars[j]){
                count++;
                chars[j]=' ';
                j++;
            }
            else{
                if(count>1) {
                    String str=Integer.toString(count);
                    for (int k=0;k<str.length();k++) {
                        chars[i+1+k] = str.charAt(k);
                    }
                }
                count=1;
                i=j;j++;
            }
        }
        if(count>1) {
            String str=Integer.toString(count);
            for (int k=0;k<str.length();k++) {
                chars[i+1+k] = str.charAt(k);
            }
        }
        //System.out.print(str.toString());
        int idx = 0;
        for(int k = 0;k < chars.length;k++) {
            if (chars[k]!=' ') {
                chars[idx]=chars[k];
                idx++;
            }
        }
        return idx;
    }
}