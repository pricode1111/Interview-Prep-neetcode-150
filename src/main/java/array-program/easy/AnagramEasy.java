class AnagramEasy {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> h = new HashMap<>();
        if(s.length() != t.length()) return false;
        for(char c : s.toCharArray()) {
            h.put(c, h.getOrDefault(c, 0)+1);
        }
        for(char c: t.toCharArray()){
            h.put(c, h.getOrDefault(c,0)-1);
        }

        for(Map.Entry<Character,Integer> e: h.entrySet()){
            if(e.getValue()!=0) return false;
        }

        return true;

    }
}
