class Solution {
    public boolean buddyStrings(String s, String goal) {
        if(s.equals(goal)) {
            int[] freq = new int[26];
            for (char c : s.toCharArray()) {
                if (++freq[c - 'a'] > 1) return true;
            }
            return false;
        }

        int[] hash_arr1 = new int[26];
        int[] hash_arr2 = new int[26];

        for(int i = 0 ; i < s.length();i++){
            hash_arr1[s.charAt(i)-'a']++;
        }
        
        for(int i = 0 ; i < goal.length();i++){
            hash_arr2[goal.charAt(i)-'a']++;
        }

        // if(Arrays.stream(hash_arr1).sum()!=Arrays.stream(hash_arr2).sum())
        if (!Arrays.equals(hash_arr1, hash_arr2)) 
        return false;
        char[] dum = new char[2];
        char[] sArr = s.toCharArray();
        boolean first = true;
        int ind=0;
        for(int i=0;i<sArr.length;i++){
            if(sArr[i]==goal.charAt(i))
                continue;
            else if(first){
                    dum[0] = sArr[i];
                    ind=i;
                    first = false;
                }
            else{
                    dum[1] = sArr[i];
                    sArr[i]=dum[0];
                    sArr[ind]=dum[1];
                    if(new String(sArr).equals(goal)){
                        return true;
                    }
                    else{
                        return false;
                    }
                }

        }

            return false;
    }
}