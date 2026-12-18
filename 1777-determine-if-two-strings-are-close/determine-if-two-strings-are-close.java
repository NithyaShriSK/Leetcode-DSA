class Solution {
    public boolean closeStrings(String s1, String s2) {
        if(s1.length()!=s2.length()) return false;
        Map<Character,Integer> map=new HashMap();
        for(int i=0;i<s1.length();i++){
            if(map.containsKey(s1.charAt(i))){
                map.put(s1.charAt(i),map.get(s1.charAt(i))+1);
            }
            else{
                map.put(s1.charAt(i),1);
            }
        }
        Map<Character,Integer> map2=new HashMap();
        for(int i=0;i<s2.length();i++){
            if(!map.containsKey(s2.charAt(i)))return false;
            if(map2.containsKey(s2.charAt(i))){
                map2.put(s2.charAt(i),map2.get(s2.charAt(i))+1);
            }
            else{
                map2.put(s2.charAt(i),1);
            }
        }
        if(map.size()!=map2.size()){
            return false;
        }
        List<Integer>li=new ArrayList();
        List<Integer>li2=new ArrayList();
        for(int val : map.values()){
            li.add(val);
        }
        for(int val : map2.values()){
            li2.add(val);
        }
        Collections.sort(li);
        Collections.sort(li2);
        for(int i=0;i<li.size();i++){
            if(!li.get(i).equals(li2.get(i))){
                return false;
            }
        }
        return true;
    }
}