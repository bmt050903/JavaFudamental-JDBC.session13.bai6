import java.util.HashSet;
import java.util.Set;

public class PhoneBookManager {
    private Set<Contact> contacts = new HashSet<>();

    public void addContact(Contact contact) {
        boolean result = contacts.add(contact);

        if (result) {
            System.out.println("Them moi thanh cong");
        } else {
            System.out.println("So dien thoai da ton tai");
        }
    }

    public void deleteContact(String phoneNumber) {
        boolean result = contacts.remove(new Contact(phoneNumber));

        if (result) {
            System.out.println("Da xoa thanh cong");
        } else {
            System.out.println("Khong tim thay lien lac");
        }
    }

    public void searchContact(String phoneNumber) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                System.out.println("Tim thay lien lac:");
                System.out.println(contact);
                return;
            }
        }

        System.out.println("Khong ton tai lien lac");
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Danh ba rong");
            return;
        }

        System.out.println("Danh sach lien lac:");
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }
}