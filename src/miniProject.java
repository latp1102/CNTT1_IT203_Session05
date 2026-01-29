import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class miniProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.print("\n===== MENU =====\n");
            System.out.println("1. Two Sum");
            System.out.println("2. Move zeroes");
            System.out.println("3. Valid Palindrome");
            System.out.println("4. Reverse words");
            System.out.println("5. Happy number");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: {
                    System.out.println("Nhập số phần tử mảng: ");
                    int n = sc.nextInt();
                    int[] arr = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("arr[ " + i + "] =");
                        arr[i] = sc.nextInt();
                    }
                    System.out.print("Nhập target: ");
                    int target = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        for (int j = i + 1; j < n; j++) {
                            if (arr[i] + arr[j] == target) {
                                System.out.println("Tìm thấy tại chỉ số: " + i + "và" + j);
                                found = true;
                                break;
                            }
                        }
                        if (found) {
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Không tìm thấy cặp số");
                    }
                    break;
                }
                case 2:{
                    System.out.println("Nhập số phần tử mảng: ");
                    int n = sc.nextInt();
                    int[] arr = new int[n];
                    for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                    }
                    int index = 0;
                    for (int i = 0; i < n; i++) {
                        if (arr[i] != 0) {
                            arr[index++] = arr[i];
                        }
                    }
                    while (index < n) {
                        arr[index++] = 0;
                    }
                    System.out.println("Mảng sau khi dồn 0: ");
                    System.out.println(Arrays.toString(arr));
                    break;
                }
                case 3: {
                    System.out.println("Nhập chuỗi: ");
                    String s = sc.nextLine();
                    s = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
                    int left = 0, right = s.length() - 1;
                    boolean isPalindrome = true;
                    while (left < right){
                        if(s.charAt(left) != s.charAt(right)){
                            isPalindrome = false;
                            break;
                        }
                        left++;
                        right--;
                    }
                    System.out.println("Kết quả: " + isPalindrome);
                    break;
                }
               case 4:{
                    System.out.println("Nhập chuỗi: ");
                    String s = sc.nextLine();
                    String[] words = s.trim().split("\\s+");
                    String result = "";
                    for (int i = words.length - 1; i >= 0; i--) {
                        result += words[i] + " ";
                    }
                    System.out.println("Kết quả: " + result.trim());
                    break;
               }
                case 5:{
                    System.out.print("Nhập số n: ");
                    int n = sc.nextInt();
                    int count = 0;
                    while (n != 1 && count < 100){
                        int sum = 0;
                        while (n > 0){
                            int digit = n % 10;
                            sum += digit * digit;
                            n/= 10;
                        }
                        n = sum;
                        count++;
                    }
                    if(n==1){
                        System.out.println("Là số hạnh phúc");
                    } else {
                        System.out.println("Không phải số hạnh phúc");
                    }
                    break;
                }
                case 0:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hơp lệ");
                    break;
            }
        }while (choice != 0);
    }
}
