import java.util.Arrays;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
//  tìm kiếm nhị phân
public class Main {
    public static void main(String[] args) {
        int[] arr = {3, 13, 45, 63, 78, 87, 91, 98, 130, 459, 672, 890};
        int value = 98;

        Arrays.sort(arr);
        int index = binarySearch(arr, value);
        if (index != -1){
            System.out.println(" Index of " + value + " is " + index);
        }else {
            System.out.println(" Not found! ");
        }
        System.out.println(" Sorted array: " + Arrays.toString(arr));
    }
    public static int binarySearch(int[] arr, int target){
        int left = 0;
        int right = arr.length - 1;
        while (left <= right){
            int mid = left + (right - left) / 2;

            if (arr[mid] == target){
                return mid;
            }else if (arr[mid] < target){
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return - 1;

    }
}