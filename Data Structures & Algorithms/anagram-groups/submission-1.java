class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> h=new HashMap<>();
        for(String s:strs){
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            String st=new String(arr);
            if(!h.containsKey(st)){
                h.put(st,new ArrayList<>());
            }
            h.get(st).add(s);
        }
        List<List<String>> l=new ArrayList<>(h.values());

        return l;
    }
}
