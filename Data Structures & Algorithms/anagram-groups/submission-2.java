class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map <String, List<String>> group = new HashMap <> (); 
       
        for (String s : strs) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);

        String keys = new String(arr);

        group.putIfAbsent(keys, new ArrayList<> ());
        group.get(keys).add(s);
        
            }
       return new ArrayList<>(group.values());
    }
}
