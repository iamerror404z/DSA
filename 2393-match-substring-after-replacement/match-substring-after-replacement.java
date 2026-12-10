class Solution {


    public boolean isSame(char ch1,char tar,Map<Character,Set<Character>> map){
        if(ch1==tar){
            return true;
        }

        if(map.containsKey(ch1) && map.get(ch1).contains(tar)){

            return true;
        }   

        return false;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        Map<Character,Set<Character>> map=new HashMap<>();

        for(char[] chr:mappings){
            Set<Character> set=map.getOrDefault(chr[1],new HashSet<>());

            set.add(chr[0]);

            map.put(chr[1],set);

        }

        int n = s.length(), m = sub.length();

        for (int i = 0; i + m <= n; i++) {
        int j = 0;
        while (j < m && isSame(s.charAt(i + j), sub.charAt(j), map)) j++;
        if (j == m) return true;
        }
        

        return false;
    }
}