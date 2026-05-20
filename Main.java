import java.util.Scanner;

public class Main {
    private static danhSach manager = new danhSach();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n**************** MENU QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: Lựa chọn của bạn:\n");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    inputNewUser();
                    break;
                case "2":
                    deleteUser();
                    break;
                case "3":
                    manager.hienThi();
                    break;
                case "4":
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }

    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("\nVui lòng ko để trống !");
        }
    }

    private static void inputNewUser() {
        String name = inputNonEmptyString("Nhập tên người dùng:");
        String email = inputNonEmptyString("Nhập email người dùng:");
        String phone = inputNonEmptyString("Nhập số điện thoại người dùng:");

        person newPerson = new person(name, email, phone);
        manager.themND(newPerson);
    }

    private static void deleteUser() {
        System.out.println("Nhập email người dùng để xóa:");
        String email = sc.nextLine().trim();

        if (manager.xoaEmail(email)) {
            System.out.println("Người dùng đã được xóa thành công.");
        } else {
            System.out.println("Không tìm thấy người dùng với email trên.");
        }
    }
}