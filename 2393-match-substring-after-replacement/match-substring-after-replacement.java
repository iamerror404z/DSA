class Solution {

    public int[] buildLps(String s){
        int size=s.length();

        int[] lps=new int[size];

        int index1=0;
        int index2=1;


        while(index2<size){
            char ch1=s.charAt(index1);
            char ch2=s.charAt(index2);

            if(ch1==ch2){
                index1++;

                lps[index2]=index1;
                index2++;
            }else{
                if(index1==0){
                    lps[index2]=0;
                    index2++;
                }else{
                    index1=lps[index1-1];

                }


            }


        }



        return lps;
    }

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
        int size1=s.length();
        int size2=sub.length();


        // int[] lps=buildLps(sub);
        // System.out.println(Arrays.toString(lps));

        // load the hashmap 

        Map<Character,Set<Character>> map=new HashMap<>();

        for(char[] chr:mappings){
            Set<Character> set=map.getOrDefault(chr[1],new HashSet<>());

            set.add(chr[0]);

            map.put(chr[1],set);

        }
        // System.out.println(map);

        // checking part
        int n = s.length(), m = sub.length();

        for (int i = 0; i + m <= n; i++) {
        int j = 0;
        while (j < m && isSame(s.charAt(i + j), sub.charAt(j), map)) j++;
        if (j == m) return true;
        }
        
        // System.out.println(index1+" : "+index2);

        return false;
    }
}