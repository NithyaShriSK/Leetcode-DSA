class Solution {
    public int maxVowels(String s, int k) {
        int max=0;
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(ch=='i' || ch=='a'||ch=='e'||ch=='o'||ch=='u'){
                count++;
            }
        }
        max=Math.max(max,count);
        for(int i=k;i<s.length();i++){
            char ch=s.charAt(i-k);
            char curr=s.charAt(i);
            if(ch=='i' || ch=='a'||ch=='e'||ch=='o'||ch=='u'){
                count--;
            }
            if(curr=='i' || curr=='a'||curr=='e'||curr=='o'||curr=='u'){
                count++;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}