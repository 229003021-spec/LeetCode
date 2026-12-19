class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
          int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
        int dif = arr[1]-arr[0];
        for(int i=1;i<n-1;i++){
            if(arr[i+1]-arr[i]!=dif)
                return false;

        }

        return true;
    
    }
}