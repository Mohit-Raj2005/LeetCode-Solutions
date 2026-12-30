class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        StringBuilder str = new StringBuilder();
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != ' ') {
                str.append(s1.charAt(i));
                if (i == s1.length() - 1) {
                    map1.put(str.toString(), map1.getOrDefault(str.toString(), 0) + 1);
                }
            }
            else {
                 map1.put(str.toString(), map1.getOrDefault(str.toString(), 0) + 1);
                str.setLength(0);
            }
        }

        str.setLength(0);
        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) != ' ') {
                str.append(s2.charAt(i));
                if(i == s2.length() - 1){
                    map2.put(str.toString(), map2.getOrDefault(str.toString(), 0) + 1);
                }
            } else {
                map2.put(str.toString(), map2.getOrDefault(str.toString(), 0) + 1);
                str.setLength(0);
            }
        }
        
        ArrayList<String> str1 = new ArrayList<>(map1.keySet());
        ArrayList<String> str2 = new ArrayList<>(map2.keySet());
        ArrayList<String> uncommon = new ArrayList<>();
        
        for (int i = 0; i < str1.size(); i++) {
            String currentKey = str1.get(i); 
            if (map2.containsKey(currentKey) == false && map1.get(currentKey) == 1) {
                uncommon.add(currentKey);
            }
        }
        for (int i = 0; i < str2.size(); i++) {
            String currentKey = str2.get(i); 
            if (map1.containsKey(currentKey) == false && map2.get(currentKey) == 1) {
                uncommon.add(currentKey);
            }
        }
        System.out.println(uncommon);
        String[] answer = new String[uncommon.size()];
        for (int i = 0; i < uncommon.size(); i++) {
            answer[i] = uncommon.get(i);
        }
        return answer;
    }
}




// we should use split function over here 

// class Solution {
//     public String[] uncommonFromSentences(String s1, String s2) {
//         String[] sp1 = s1.split(" ");
//         String[] sp2= s2.split(" ");
//         ArrayList <String> l = new ArrayList<>();
//         HashMap<String,Integer> m = new HashMap<>();
        
        
//         for(String word:sp1){
//             m.put(word,m.getOrDefault(word,0)+1);
//         }
//         for(String word:sp2){
//             m.put(word,m.getOrDefault(word,0)+1);
//         }
        
//         for(Map.Entry<String,Integer> e:m.entrySet()){
//             if(e.getValue()==1){
//                 l.add(e.getKey());
//             }
//         }
//         String res[]  =new String[l.size()];
//         l.toArray(res);

//         return res;
//     }
// }