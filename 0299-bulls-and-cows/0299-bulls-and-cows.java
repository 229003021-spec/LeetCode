class Solution {
    public String getHint(String secret, String guess) {
        int A=0;
        for(int i=0;i<secret.length();i++){
            if(secret.charAt(i)==guess.charAt(i))
                A++;
        }
        int[] hash_arr1 = new int[10];
        int[] hash_arr2 = new int[10];
        for(int i=0;i<secret.length();i++){
            hash_arr1[secret.charAt(i)-'0']++;
            hash_arr2[guess.charAt(i)-'0']++;
        }
        int B=0;
        for(int i=0;i<10;i++){
            if(hash_arr1[i]>hash_arr2[i])
                B+=hash_arr2[i];
            else if(hash_arr1[i]==hash_arr2[i])
                B+=hash_arr1[i];
            else
                B+=hash_arr1[i];
        }
        B=B-A;
        return A+"A"+B+"B";
    }
}