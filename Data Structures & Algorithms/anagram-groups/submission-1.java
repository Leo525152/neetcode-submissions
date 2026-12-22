class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> map = new HashMap<>();

        for(String word  : strs){
            char[] w_sort = word.toCharArray();
            Arrays.sort(w_sort);
            String var = new String(w_sort);
            map.computeIfAbsent(var, k -> new ArrayList<>()).add(word);
        }

    return new ArrayList<>(map.values());
}
}