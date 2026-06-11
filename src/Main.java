import java.util.Scanner;

public class Main {
    private static PhoneBookManager phoneBookManager = new PhoneBookManager();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            menu();

            System.out.print("Lua chon cua ban: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addContact();
                    break;

                case 2:
                    deleteContact();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    phoneBookManager.displayContacts();
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh");
                    System.exit(0);
                    break;

                default:
                    System.err.println("Sai lua chon");
            }

        } while (true);
    }

    public static void menu() {
        System.out.println("==================== MENU ====================");
        System.out.println("1. Them lien lac");
        System.out.println("2. Xoa lien lac theo so dien thoai");
        System.out.println("3. Tim kiem lien lac");
        System.out.println("4. Hien thi danh ba");
        System.out.println("0. Thoat");
        System.out.println("==============================================");
    }

    public static void addContact() {
        System.out.println("Nhap vao thong tin danh ba");

        System.out.print("Nhap ten: ");
        String name = sc.nextLine();

        System.out.print("Nhap so dien thoai: ");
        String phoneNumber = sc.nextLine();

        Contact contact = new Contact(name, phoneNumber);
        phoneBookManager.addContact(contact);
    }

    public static void deleteContact() {
        System.out.print("Nhap so dien thoai can xoa: ");
        String phoneNumber = sc.nextLine();

        phoneBookManager.deleteContact(phoneNumber);
    }

    public static void searchContact() {
        System.out.print("Nhap so dien thoai can tim: ");
        String phoneNumber = sc.nextLine();

        phoneBookManager.searchContact(phoneNumber);
    }
}