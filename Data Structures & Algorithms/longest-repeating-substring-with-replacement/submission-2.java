class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> seen = new HashMap<>();
        int n = s.length();
        int res = 0;
        int l = 0, maxf = 0;

        
            for (int r = 0; r < n; r++) {
               seen.put(s.charAt(r), seen.getOrDefault(s.charAt(r), 0) + 1);
               maxf = Math.max(maxf, seen.get(s.charAt(r)));

                 while ((r - l + 1) - maxf > k) {
                seen.put(s.charAt(l), seen.get(s.charAt(l)) - 1);
                l++;
             }
             res = Math.max(res, r - l + 1);


          }
         
           return res;
    }

           
}

