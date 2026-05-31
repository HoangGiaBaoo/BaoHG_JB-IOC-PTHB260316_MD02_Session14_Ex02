import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChuyenDoiChuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> hopLe = new ArrayList<>();
        int soChuoiHopLe = 0;
        int soChuoiKhongHopLe = 0;

        System.out.println("Nhập các chuỗi (gõ 'exit' để kết thúc):");
        while (true) {
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            try {
                int so = Integer.parseInt(input);
                hopLe.add(so);
                soChuoiHopLe++;
            } catch (NumberFormatException e) {
                soChuoiKhongHopLe++;
            }
        }

        System.out.println("Số chuỗi hợp lệ: " + soChuoiHopLe);
        System.out.println("Số chuỗi không hợp lệ: " + soChuoiKhongHopLe);
        System.out.println("Danh sách số nguyên hợp lệ: " + hopLe);
    }
}