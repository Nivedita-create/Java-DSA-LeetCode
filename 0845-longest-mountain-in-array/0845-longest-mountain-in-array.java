class Solution {
    public int longestMountain(int[] ar) {
        int n = ar.length;
        int longest = 0;
        int i = 1;

        while (i < n - 1) {
            if (ar[i - 1] < ar[i] && ar[i] > ar[i + 1]) {

                int left = i - 1;
                int right = i + 1;

                while (left > 0 && ar[left - 1] < ar[left]) {
                    left--;
                }

                while (right < n - 1 && ar[right] > ar[right + 1]) {
                    right++;
                }

                int length = right - left + 1;
                longest = Math.max(longest, length);

                i = right;

            } else {
                i++;
            }
        }

        return longest;
    }
}