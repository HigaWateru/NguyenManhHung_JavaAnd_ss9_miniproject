import entity.ProductDatabase;

import java.util.Scanner;

class Main {
    public static void Menu() {
        System.out.println("________MENU________");
        System.out.println("1. Thêm mới sản phẩm");
        System.out.println("2. Xem danh sách sản phẩm");
        System.out.println("3. Cập nhật thông tin sản phẩm");
        System.out.println("4. Xoá sản phẩm");
        System.out.println("5. Thoát");
        System.out.println("____________________");
        System.out.print("Lựa chọn: ");
    }
    public static void addItem() {
        System.out.println("Thêm sản phẩm: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase database = new ProductDatabase();
        int choose = 0;
        do {
            Menu();
            choose = sc.nextInt();
            switch (choose) {
                case 1:
                    addItem();
                    break;
            }

        } while (choose != 5);
    }
}
