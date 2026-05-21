class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>> map = new HashMap<>();

        for(String s :strs){
            String key = sortChars(s);
            map.computeIfAbsent(key,k->new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    private String sortChars(String s){
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}
