class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> m1 = new HashMap<>();
        HashMap<Character,Integer> m2 = new HashMap<>();
        for(Character i : s.toCharArray()){
            m1.put(i,m1.getOrDefault(i,0)+1);
        }
        for(Character i : t.toCharArray()){
            m2.put(i,m2.getOrDefault(i,0)+1);
        }
        return m1.equals(m2);
    }
}
