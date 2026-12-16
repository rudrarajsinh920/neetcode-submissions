class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> sub = new HashMap<> ();
        int l = 0, res = 0;
        
        for (int r = 0; r < s.length(); r++) {
            if (sub.containsKey(s.charAt(r))) {
                l = Math.max(sub.get(s.charAt(r)) + 1, l);
            }

            sub.put(s.charAt(r), r);
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
