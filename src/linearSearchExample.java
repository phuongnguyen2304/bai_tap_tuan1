import java.util.Scanner;
// tìm kiếm tuyến tính

public class linearSearchExample {
    public static int linearSearch(int[] arr, int key){
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Nhập số phần tử của mảng :");
        int n = scanner.nextInt();
        int [] arr = new int[n];

        System.out.println(" Nhập các phần tử : ");
        for (int i = 0; i < n; i++){
            System.out.println("arr[" + i + "] = ");
            arr[i] = scanner.nextInt();
        }
        System.out.println(" Nhập giá trị cần tìm: ");
        int key= scanner.nextInt();
        int result = linearSearch(arr, key);

        if (result != -1){
            System.out.println(" Tìm thấy tại vị trí : " + result);
        }else {
            System.out.println(" Không tìm thấy phần tử trong mảng. ");
        }
        scanner.close();
    }
}
