class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        // //approach 1
        // Map<Character, Integer> map1 = new HashMap<>();
        // for(char c : s.toCharArray()){
        //     map1.put(c, map1.getOrDefault(c, 0)+1);
        // }

        // Map<Character, Integer> map2 = new HashMap<>();
        // for(char c : t.toCharArray()){
        //     map2.put(c, map2.getOrDefault(c, 0)+1);
        // }
        // // for(char c : map1.keySet()){
        // //     if(!map1.get(c).equals( map2.get(c))) return false;
        // // }
        // // return true;
        // return map1.equals(map2);

        // //approach 2
        // Map<Character, Integer> map = new HashMap<>();
        // for(char c:s.toCharArray()){
        //     map.put(c, map.getOrDefault(c, 0)+1);
        // }
        // for(char c : t.toCharArray()){
        //     map.put(c, map.getOrDefault(c, 0)-1);
        // }
        // for(int count: map.values()){
        //     if(count != 0) return false;
        // }
        // return true;

        //approach 3
        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for(int n : count){
            if(n != 0)return false;
        }
        return true;
    }
}
