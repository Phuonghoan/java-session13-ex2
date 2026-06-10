import java.util.ArrayList;
import java.util.Scanner;

interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

class Student {
    private String id;
    private String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void displayInfo() {
        System.out.println("ID : " + id + " , Tên sinh viên: " + name);
    }
}

class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> students = new ArrayList<>();

    @Override
    public void add(Student item) {
        students.add(item);
        System.out.println("Sinh viên đã được thêm thành công.");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < students.size()) {
            students.set(index, item);
            System.out.println("Sinh viên đã được sửa thành công.");
        } else {
            System.out.println("Không tìm thấy sinh viên cần sửa.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
            System.out.println("Đã xóa thành công sinh viên!");
        } else {
            System.out.println("Không tìm thấy sinh viên cần xóa.");
        }
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên đang trống.");
        } else {
            for (int i = 0; i < students.size(); i++) {
                System.out.print((i + 1) + ". ");
                students.get(i).displayInfo();
            }
        }
    }

    public int findById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }
}

public class AttendanceProgram {
    static Scanner scanner = new Scanner(System.in);
    static AttendanceManager manager = new AttendanceManager();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    updateStudent();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

            System.out.println();

        } while (choice != 5);
    }

    public static void addStudent() {
        System.out.print("Nhập id sinh viên: ");
        String id = scanner.nextLine();

        System.out.print("Nhập tên sinh viên: ");
        String name = scanner.nextLine();

        Student student = new Student(id, name);
        manager.add(student);
    }

    public static void updateStudent() {
        manager.display();

        System.out.print("Nhập id sinh viên cần sửa: ");
        String id = scanner.nextLine();

        int index = manager.findById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên cần sửa.");
            return;
        }

        System.out.print("Nhập id mới sinh viên: ");
        String newId = scanner.nextLine();

        System.out.print("Nhập tên mới sinh viên: ");
        String newName = scanner.nextLine();

        Student newStudent = new Student(newId, newName);
        manager.update(index, newStudent);
    }

    public static void deleteStudent() {
        manager.display();

        System.out.print("Nhập id sinh viên cần xóa: ");
        String id = scanner.nextLine();

        int index = manager.findById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên cần xóa.");
            return;
        }

        manager.delete(index);
    }
}