class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map= new HashMap<>();
        List<List<String>> result= new ArrayList<>();

        for( String s: strs){

            char [] charArray= s.toCharArray();
            Arrays.sort(charArray);

            String key= new String(charArray);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);

            // if(map.containsKey(key)){
            //     map.get(key).add(s);
            // }
            // else {
            //     map.put(key, new ArrayList());
            //     map.get(key).add(s);
            // } 
            
        }
       for( Map.Entry<String, List<String>> entry: map.entrySet()){
                result.add(entry.getValue());
        }
        
       return new ArrayList<>(map.values());
    }
}
