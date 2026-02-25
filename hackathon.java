import java.util.Scanner;

public class hackathon {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== MENU =====");
        System.out.println("1. Câu 1 - Phần 1 ");
        System.out.println("2. Câu 1 - Phần 2 ");
        System.out.println("3. Câu 2 - Phần 1 ");
        System.out.println("4. Câu 2 - Phần 2 ");
        System.out.println("5. Câu 3 ");
        System.out.print("Chọn bài: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                cau1Phan1();
                break;
            case 2:
                cau1Phan2();
                break;
            case 3:
                cau2Phan1();
                break;
            case 4:
                cau2Phan2();
                break;
            case 5:
                cau3();
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    public static void cau1Phan1() {
        String input = sc.nextLine();

        if (input == null || input.length() == 0) {
            System.out.println("Lỗi Không nhập nội dung");
            return;
        }

        int soChuCai = 0;
        int soChuSo = 0;
        int kyTuDacBiet = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isLetter(c)) {
                soChuCai++;
            } else if (Character.isDigit(c)) {
                soChuSo++;
            } else {
                kyTuDacBiet++;
            }
        }

        System.out.println("Số chữ cái:" + soChuCai);
        System.out.println("Số chữ số:" + soChuSo);
        System.out.println("Ký tự đặc biệt:" + kyTuDacBiet);
    }

    public static void cau1Phan2() {
        String input = sc.nextLine();

        if (input == null || input.length() == 0) {
            System.out.println("Lỗi Không nhập nội dung");
            return;
        }

        boolean doiXung = true;
        int n = input.length();

        for (int i = 0; i < n / 2; i++) {
            if (input.charAt(i) != input.charAt(n - 1 - i)) {
                doiXung = false;
                break;
            }
        }

        if (doiXung) {
            System.out.println("Chuỗi đối xứng");
        } else {
            System.out.println("Chuỗi không đối xứng");
        }
    }

    public static void cau2Phan1() {
        int n = sc.nextInt();

        if (n <= 0 || n >= 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean doiXung = true;

        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                doiXung = false;
                break;
            }
        }

        if (doiXung) {
            System.out.println("Mảng đối xứng");
        } else {
            System.out.println("Mảng không đối xứng");
        }
    }

    public static void cau2Phan2() {
        int n = sc.nextInt();

        if (n <= 0 || n >= 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxCount = 0;
        int soXuatHienNhieuNhat = arr[0];

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                soXuatHienNhieuNhat = arr[i];
            }
        }

        System.out.println("Số xuất hiện nhiều nhất: " + soXuatHienNhieuNhat);
        System.out.println("Số lần xuất hiện: " + maxCount);
    }

    public static void cau3() {
        int n = sc.nextInt();

        if (n <= 0 || n >= 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }
    }
}