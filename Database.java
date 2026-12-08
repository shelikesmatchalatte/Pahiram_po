import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static List<User> users = new ArrayList<>();
    private static List<Equipment> equipmentList = new ArrayList<>();
    private static List<BorrowingRequest> requestList = new ArrayList<>();
    private static List<BorrowingRecord> recordList = new ArrayList<>();

    static {
        initializeData();
    }

    public static void initializeData() {
        users.add(new Student("25-00248", "Princess Joy Amador", "1234"));
        users.add(new Student("25-06905", "John Carl Omega", "1234"));
        users.add(new Student("25-01859", "Phia Taganna", "1234"));
        users.add(new StaffFaculty("FAC-101", "Ms. Fatima Marie Agdon", "1234"));
        users.add(new StaffFaculty("FAC-102", "Ms. Joy Amador", "1234"));
        users.add(new AdminCustodian("ADMIN-01", "IT Custodian Admin", "IT Dept", "1234"));
        users.add(new AdminCustodian("ADMIN-02", "Property Office Admin", "Property Office", "1234"));

        // Equipment items with quantities
        equipmentList.add(new Equipment("EQ-001", "Epson LCD Projector", "IT Dept", 5));
        equipmentList.add(new Equipment("EQ-002", "Sony Mirrorless Camera", "AV Dept", 3));
        equipmentList.add(new Equipment("EQ-003", "Dell Latitude Laptop", "IT Dept", 10));
        
        Equipment soundSys = new Equipment("EQ-004", "Portable Sound System", "Music Club", 2);
        soundSys.updateStatus(EquipmentStatus.RESERVED);
        equipmentList.add(soundSys);

        equipmentList.add(new Equipment("EQ-005", "Canon DSLR Camera", "Photography Club", 4));
    }

    public static List<User> getUsers() { return users; }
    public static List<Equipment> getEquipmentList() { return equipmentList; }
    public static List<BorrowingRequest> getRequestList() { return requestList; }
    public static List<BorrowingRecord> getRecordList() { return recordList; }

    public static void addRequest(BorrowingRequest req) { requestList.add(req); }
    public static void addRecord(BorrowingRecord rec) { recordList.add(rec); }

    // Added findUser method to resolve compilation error
    public static User findUser(String id, String roleType) {
        for (User u : users) {
            if (u.login(id) && u.getUserType().equalsIgnoreCase(roleType)) {
                return u;
            }
        }
        return null;
    }

    public static Equipment findEquipmentByID(String id) {
        for (Equipment eq : equipmentList) {
            if (eq.getEquipmentID().equalsIgnoreCase(id)) return eq;
        }
        return null;
    }
}