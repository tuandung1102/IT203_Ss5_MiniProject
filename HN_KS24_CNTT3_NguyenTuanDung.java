import java.util.Scanner;
import java.util.regex.Pattern;

public class HN_KS24_CNTT3_NguyenTuanDung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mssvArray = new String[100];
        int currentSize = 0;
        String regexPattern = "^B\\d{7}$";
        Pattern pattern = Pattern.compile(regexPattern);

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Hien thi");
            System.out.println("2. Them moi");
            System.out.println("3. Cap nhat");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("6. Thoat");
            System.out.print("Chon: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (currentSize == 0) {
                        System.out.println("Danh sach rong");
                    } else {
                        for (int i = 0; i < currentSize; i++) {
                            System.out.println((i + 1) + ". " + mssvArray[i]);
                        }
                    }
                    break;
                case 2:
                    if (currentSize == 100) {
                        System.out.println("Mang day");
                        break;
                    }
                    String newMssv;
                    do {
                        System.out.print("Nhap MSSV moi: ");
                        newMssv = sc.nextLine();
                        if (!pattern.matcher(newMssv).matches()) {
                            System.out.println("Sai dinh dang");
                        }
                    } while (!pattern.matcher(newMssv).matches());
                    mssvArray[currentSize] = newMssv;
                    currentSize++;
                    break;
                case 3:
                    System.out.print("Nhap vi tri (1-" + currentSize + "): ");
                    int updateIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    if (updateIndex < 0 || updateIndex >= currentSize) {
                        System.out.println("Vi tri khong hop le");
                        break;
                    }
                    String updatedMssv;
                    do {
                        System.out.print("Nhap MSSV moi: ");
                        updatedMssv = sc.nextLine();
                        if (!pattern.matcher(updatedMssv).matches()) {
                            System.out.println("Sai dinh dang");
                        }
                    } while (!pattern.matcher(updatedMssv).matches());
                    mssvArray[updateIndex] = updatedMssv;
                    break;
                case 4:
                    System.out.print("Nhap MSSV can xoa: ");
                    String deleteMssv = sc.nextLine();
                    int deleteIndex = -1;
                    for (int i = 0; i < currentSize; i++) {
                        if (mssvArray[i].equals(deleteMssv)) {
                            deleteIndex = i;
                            break;
                        }
                    }
                    if (deleteIndex == -1) {
                        System.out.println("Khong tim thay");
                        break;
                    }
                    for (int i = deleteIndex; i < currentSize - 1; i++) {
                        mssvArray[i] = mssvArray[i + 1];
                    }
                    currentSize--;
                    break;
                case 5:
                    System.out.print("Nhap chuoi tim kiem: ");
                    String searchString = sc.nextLine().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < currentSize; i++) {
                        if (mssvArray[i].toLowerCase().contains(searchString)) {
                            System.out.println(mssvArray[i]);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Khong tim thay");
                    }
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }
}