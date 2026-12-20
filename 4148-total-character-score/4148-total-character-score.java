class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
    
    int word_len = word.length();
    int limits_length = limits.length;
    int score=0;
    
    for(int i=0;i<limits_length;i++){
        int temp = limits[i];
        int j=0;
        while(temp>0 ){
            if(chars.charAt(i)==word.charAt(j)){
                score++;
                temp--;
            }
            j++;
            if(j==word_len)
                break;
            
        }
    }

        return score;
    }
}