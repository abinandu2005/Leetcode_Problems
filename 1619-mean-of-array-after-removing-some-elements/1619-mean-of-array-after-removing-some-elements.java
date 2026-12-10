class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);

        double sum = 0;
        int n = arr.length;
        
        for (int i = n / 20; i < n - n / 20; i++) {
            sum += arr[i];
        }

        return sum / (n * 0.9);
    }
}