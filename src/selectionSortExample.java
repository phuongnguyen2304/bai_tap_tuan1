import java.util.Scanner;

public class selectionSortExample {
    public static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length - 1; i++){
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++){
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;

                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

    }
    public static void printArray(int[] arr){
        for (int x : arr){
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println(" Nhập các phần tử: ");
        for (int i = 0; i < n; i++){
            System.out.print("arr[" + i + "] = ");
            arr[i] = scanner.nextInt();
        }
        selectionSort(arr);
        System.out.println(" Mảng sau khi sắp xếp : ");
        printArray(arr);
        scanner.close();
    }
}
