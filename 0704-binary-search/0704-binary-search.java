class Solution {
    public int search(int[] ar, int target) {
        int start = 0, end = ar.length-1;
        while(start<=end){
            int mid = (start + end)/2;
            if (ar[mid] == target) return mid;
            else if(ar[mid]<target) start = mid+1;
            else end = mid-1;
        }
        return -1;
        
    }
}