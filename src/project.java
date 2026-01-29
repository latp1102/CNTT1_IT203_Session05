import java.util.Scanner;
import java.util.regex.Pattern;

public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mssvList = new String[100];
        int count = 0;
        String regex = "^B\\d{7}$";
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV theo index");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    if (count == 0) {
                        System.out.println("Danh sách MSSV đang rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + mssvList[i]);
                        }
                    }
                    break;
                case 2:
                    if (count >= 100) {
                        System.out.println("Mảng đã đầy, không thể thêm");
                        break;
                    }

                    String newMSSV;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        newMSSV = sc.nextLine();

                        if (!Pattern.matches(regex, newMSSV)) {
                            System.out.println("Sai định dạng");
                        }
                    } while (!Pattern.matches(regex, newMSSV));

                    mssvList[count] = newMSSV;
                    count++;
                    System.out.println("Thêm MSSV thành công");
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng");
                        break;
                    }

                    System.out.print("Nhập index cần sửa (1 - " + count + "): ");
                    int index = Integer.parseInt(sc.nextLine()) - 1;

                    if (index < 0 || index >= count) {
                        System.out.println("Index không hợp lệ!");
                        break;
                    }

                    String updateMSSV;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        updateMSSV = sc.nextLine();

                        if (!Pattern.matches(regex, updateMSSV)) {
                            System.out.println("Sai định dạng MSSV!");
                        }
                    } while (!Pattern.matches(regex, updateMSSV));

                    mssvList[index] = updateMSSV;
                    System.out.println("Cập nhật thành công!");
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }

                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteMSSV = sc.nextLine();

                    int pos = -1;
                    for (int i = 0; i < count; i++) {
                        if (mssvList[i].equalsIgnoreCase(deleteMSSV)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("Không tìm thấy MSSV");
                        break;
                    }
                    for (int i = pos; i < count - 1; i++) {
                        mssvList[i] = mssvList[i + 1];
                    }
                    mssvList[count - 1] = null;
                    count--;
                    System.out.println("Xóa MSSV thành công");
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Thoát chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 0);
    }
}
