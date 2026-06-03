import java.util.Scanner;

public class BubbleSortExample {
    //sắp xếp nổi bọt
    public static void bubbleSort(int[] arr){
        for (int k = 1; k < arr.length; k++){
            for (int i = 0; i < arr.length - k; i++){
                if (arr[i] > arr[i + 1]){
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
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
        System.out.println(" Nhập các phần tử:  ");
        for (int i = 0; i < n; i++){
            System.out.print("arr[" + i + "] = ");
            arr[i] = scanner.nextInt();

        }
        bubbleSort(arr);
        System.out.println(" Mảng sau khi sắp xếp: ");
        printArray(arr);
        scanner.close();
    }
}
