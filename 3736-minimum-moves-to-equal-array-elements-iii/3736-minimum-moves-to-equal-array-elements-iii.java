class Solution {
    public int minMoves(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max) max = arr[i];
        }
        int i = 0;
        int count = 0;
        while(i<arr.length){
            if(arr[i] < max) {
                arr[i]++;
                count++;
            }
            else i++;
        }
        return count;
    }
}