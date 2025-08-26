package countLessEq;
import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    private static int binarySearch(int [] arr , int target){
        
        int left = 0 ;
        int right = arr.length - 1;
        int count = 0 ;
        while(left <= right){
            int mid = left + (right - left)/2;
            
            if(arr[mid] <= target){
                count += (mid - left) + 1;
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return count;
    }
    public static ArrayList<Integer> countLessEq(int a[], int b[]) {
        // code here
        Arrays.sort(b);
         ArrayList<Integer> list  = new  ArrayList<>();
         int freq = 0 ;
        for(int i = 0 ; i < a.length ; i++){
            freq = binarySearch(b , a[i]);
            list.add(freq);
        }
        
        return list;
    }
}