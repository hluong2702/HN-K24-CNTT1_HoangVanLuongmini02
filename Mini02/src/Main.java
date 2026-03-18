import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true){
            System.out.println("----Quản lí sản phẩm----");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xem sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = sc.nextInt();

            switch (choice){
                case 1:

                    break;
                case 2:
                    break;

            }
        }
        

    }
}