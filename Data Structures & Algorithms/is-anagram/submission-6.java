class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> string1 = new HashMap();
        HashMap<Character,Integer> string2 = new HashMap();

        if(s.length() != t.length()){
            return false;
        }

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            string1.put(c, string1.getOrDefault(c, 0)+1);
        }
         for(int i = 0; i < t.length(); i++){
            char c = t.charAt(i);
            string2.put(c, string2.getOrDefault(c, 0)+1);
        }
        if(string1.equals(string2)){
            return true;
        }
        return false;
    }
    public void main(String[] args){

    }
}
