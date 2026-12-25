class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> hashMaps = new HashMap<>();
        HashMap<Character, Integer> hashMapt = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(hashMaps.containsKey(s.charAt(i))){
                char c=s.charAt(i);
                int k=hashMaps.get(c);
                hashMaps.put(c,k+1);
            }else {
                hashMaps.put(s.charAt(i),1);
            }
        }
        for(int j=0;j<t.length();j++){
            if(hashMapt.containsKey(t.charAt(j))){
                char c=t.charAt(j);
                int k=hashMapt.get(c);
                hashMapt.put(c,k+1);
            }else {
                hashMapt.put(t.charAt(j),1);
            }
        }
        if(hashMaps.equals(hashMapt)){
            return true;
        }
        return false;
    }
}
