import java.util.ArrayList;

public class danhSach {
    private ArrayList<person> userList;

    public danhSach() {
        this.userList = new ArrayList<>();
    }

    public void themND(person person) {
        userList.add(person);
        System.out.println("Người dùng đã được thêm thành công.");
    }

    public boolean xoaEmail(String email) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getEmail().equalsIgnoreCase(email)) {
                userList.remove(i);
                return true;
            }
        }
        return false;
    }

    public void hienThi() {
        System.out.println("\nDanh sách người dùng:");
        if (userList.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        for (person p : userList) {
            System.out.println(p);
        }
    }
}