import java.util.*;
import java.util.stream.Collectors;

public class SchoolManagement {
    private List<User> users;
    private static final String USERS_FILE = "users.txt";
    private User currentUser;
    private Scanner scanner;

    public SchoolManagement() {
        this.users = FileHandler.loadFromText(USERS_FILE);
        this.scanner = new Scanner(System.in);

            // If no users exist (or file is empty), create default admin
        if (users.isEmpty()) {
            users.add(new Admin("admin", "admin123"));
            FileHandler.saveToText(users, USERS_FILE);
            System.out.println("Default admin created: username=admin, password=admin123");
        }
//        private void saveData() {
//            FileHandler.saveToText(users, USERS_FILE);
//        }

        }


    public void start() {
        while (true) {
            System.out.println("\nSchool Management System");
            System.out.println("1. Login");
            System.out.println("2. About us");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        login();
                        break;
                    case 3:
                        System.out.println("Exiting system...");
                       break;
                    case 2:
                        About_us();
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    public void About_us(){
        System.out.println("Welcome to [Your School Management System Name], a comprehensive platform designed to streamline school operations, enhance communication, and improve academic performance. Our mission is to empower educational institutions with innovative tools that simplify administrative tasks, foster collaboration, and support student success.\n" +
                "\n" +
                "Who We Are\n" +
                "[Your Company Name] is a trusted provider of school management solutions, dedicated to transforming education through technology. " +
                "\nWith years of experience in the EdTech industry, " +
                "we understand the challenges faced by schools, teachers, parents, and students. Our team is committed to delivering a user-friendly, secure, and " +
                "scalable system tailored to meet the needs of modern educational institutions.\n" +
                "\n" +
                "Our Vision\n" +
                "To revolutionize school management by integrating cutting-edge technology that promotes efficiency, transparency, and excellence in education.\n" +
                "\n" +
                "Our Mission\n" +
                "Simplify administrative tasks with automated processes.\n" +
                "\n" +
                "Enhance communication between schools, teachers, parents, and students.\n" +
                "\n" +
                "Provide real-time access to academic records, attendance, and performance analytics.\n" +
                "\n" +
                "Support educators with tools for effective classroom management.\n" +
                "\n" +
                "Ensure data security and privacy for all users.\n" +
                "\n" +
                "Why Choose Us?\n" +
                "✅ User-Friendly Interface – Easy navigation for all stakeholders.\n" +
                "✅ Customizable Features – Adaptable to your school’s unique needs.\n" +
                "✅ 24/7 Support – Dedicated assistance whenever you need it.\n" +
                "✅ Cloud-Based & Secure – Access data anytime, anywhere, with robust security.\n" +
                "✅ Affordable & Scalable – Solutions for schools of all sizes.\n" +
                "\n" +
                "Join thousands of schools that trust [Your School Management System Name] to enhance productivity and academic excellence.\n" +
                "\n" +
                "Contact Us:\n" +
                "\uD83D\uDCE7 Email: [Your Email]\n" +
                "\uD83C\uDF10 Website: [Your Website]\n" +
                "\uD83D\uDCDE Phone: [Your Contact Number]\n" +
                "\n" +
                "Empowering Education, Simplifying Management.");
    }

    private void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Optional<User> userOpt = users.stream()
                .filter(u -> u.getName().equals(username) && u.getPassword().equals(password))
                .findFirst();

        if (userOpt.isPresent()) {
            currentUser = userOpt.get();
            System.out.println("Login successful! Welcome, " + currentUser.getName());
            showUserMenu();
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private void showUserMenu() {
        if (currentUser instanceof Admin) {
            showAdminMenu();
        } else if (currentUser instanceof Teacher) {
            showTeacherMenu();
        } else if (currentUser instanceof Student) {
            showStudentMenu();
        }
    }

    private void showAdminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Add Teacher");
            System.out.println("6. View All Teachers");
            System.out.println("7. Update Teacher");
            System.out.println("8. Delete Teacher");
            System.out.println("9. Update My Profile");
            System.out.println("10. View My Profile");
            System.out.println("11. Logout");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        addTeacher();
                        break;
                    case 6:
                        viewAllTeachers();
                        break;
                    case 7:
                        updateTeacher();
                        break;
                    case 8:
                        deleteTeacher();
                        break;
                    case 9:
                        updateAdminProfile(); // New method
                        break;
                    case 10:
                        viewAdminProfile();  // New method
                        break;
                    case 11:
                        currentUser = null;
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void showTeacherMenu() {
        while (true) {
            System.out.println("\nTeacher Menu");
            System.out.println("1. View Student Results");
            System.out.println("2. Add/Update Student Result");
            System.out.println("3. View Profile");
            System.out.println("4. Update Profile");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        viewStudentResults();
                        break;
                    case 2:
                        addOrUpdateStudentResult();
                        break;
                    case 3:
                        viewProfile();
                        break;
                    case 4:
                        updateProfile();
                        break;
                    case 5:
                        currentUser = null;
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void showStudentMenu() {
        while (true) {
            System.out.println("\nStudent Menu");
            System.out.println("1. View Results");
            System.out.println("2. View Profile");
            System.out.println("3. Update Profile");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        viewMyResults();
                        break;
                    case 2:
                        viewProfile();
                        break;
                    case 3:
                        updateProfile();
                        break;
                    case 4:
                        currentUser = null;
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Student CRUD operations
    private void addStudent() {
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter class name: ");
            String className = scanner.nextLine();
            System.out.print("Enter parent name: ");
            String parentName = scanner.nextLine();

            // Generate password (simple implementation)
            String password = name.toLowerCase().replaceAll("\\s+", "") + "123";

            Student student = new Student(name, password, className, parentName);
            student.setId(generateId("STU"));
            users.add(student);
            FileHandler.saveToText(users, USERS_FILE);

            System.out.println("Student added successfully!");
            System.out.println("Generated password: " + password);
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    private void viewAllStudents() {
        List<Student> students = users.stream()
                .filter(u -> u instanceof Student)
                .map(u -> (Student) u)
                .collect(Collectors.toList());

        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\nList of Students:");
            students.forEach(System.out::println);
        }
    }

    private void updateStudent() {
        try {
            viewAllStudents();
            System.out.print("Enter student ID to update: ");
            String id = scanner.nextLine();

            Optional<Student> studentOpt = users.stream()
                    .filter(u -> u instanceof Student && u.getId().equals(id))
                    .map(u -> (Student) u)
                    .findFirst();

            if (studentOpt.isPresent()) {
                Student student = studentOpt.get();
                System.out.print("Enter new name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) student.setName(name);

                System.out.print("Enter new class name (leave blank to keep current): ");
                String className = scanner.nextLine();
                if (!className.isEmpty()) student.setClassName(className);

                System.out.print("Enter new parent name (leave blank to keep current): ");
                String parentName = scanner.nextLine();
                if (!parentName.isEmpty()) student.setParentName(parentName);

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            viewAllStudents();
            System.out.print("Enter student ID to delete: ");
            String id = scanner.nextLine();

            boolean removed = users.removeIf(u -> u instanceof Student && u.getId().equals(id));

            if (removed) {
                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }

    // Teacher CRUD operations (similar to Student)
    private void addTeacher() {
        try {
            System.out.print("Enter teacher name: ");
            String name = scanner.nextLine();
            System.out.print("Enter subject: ");
            String subject = scanner.nextLine();
            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            // Generate password
            String password = name.toLowerCase().replaceAll("\\s+", "") + "123";

            Teacher teacher = new Teacher(name, password, subject, salary);
            teacher.setId(generateId("TCH"));
            users.add(teacher);
            FileHandler.saveToText(users, USERS_FILE);

            System.out.println("Teacher added successfully!");
            System.out.println("Generated password: " + password);
        } catch (Exception e) {
            System.out.println("Error adding teacher: " + e.getMessage());
        }
    }

    private void viewAllTeachers() {
        List<Teacher> teachers = users.stream()
                .filter(u -> u instanceof Teacher)
                .map(u -> (Teacher) u)
                .collect(Collectors.toList());

        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
        } else {
            System.out.println("\nList of Teachers:");
            teachers.forEach(System.out::println);
        }
    }

    private void updateTeacher() {
        try {
            viewAllTeachers();
            System.out.print("Enter teacher ID to update: ");
            String id = scanner.nextLine();

            Optional<Teacher> teacherOpt = users.stream()
                    .filter(u -> u instanceof Teacher && u.getId().equals(id))
                    .map(u -> (Teacher) u)
                    .findFirst();

            if (teacherOpt.isPresent()) {
                Teacher teacher = teacherOpt.get();
                System.out.print("Enter new name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) teacher.setName(name);

                System.out.print("Enter new subject (leave blank to keep current): ");
                String subject = scanner.nextLine();
                if (!subject.isEmpty()) teacher.setSubject(subject);

                System.out.print("Enter new salary (leave blank to keep current): ");
                String salaryStr = scanner.nextLine();
                if (!salaryStr.isEmpty()) teacher.setSalary(Double.parseDouble(salaryStr));

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Teacher updated successfully!");
            } else {
                System.out.println("Teacher not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error updating teacher: " + e.getMessage());
        }
    }

    private void deleteTeacher() {
        try {
            viewAllTeachers();
            System.out.print("Enter teacher ID to delete: ");
            String id = scanner.nextLine();

            boolean removed = users.removeIf(u -> u instanceof Teacher && u.getId().equals(id));

            if (removed) {
                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Teacher deleted successfully!");
            } else {
                System.out.println("Teacher not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error deleting teacher: " + e.getMessage());
        }
    }

    // Result management
    private void viewStudentResults() {
        try {
            viewAllStudents();
            System.out.print("Enter student ID to view results: ");
            String id = scanner.nextLine();

            Optional<Student> studentOpt = users.stream()
                    .filter(u -> u instanceof Student && u.getId().equals(id))
                    .map(u -> (Student) u)
                    .findFirst();

            if (studentOpt.isPresent()) {
                Student student = studentOpt.get();
                Map<String, Double> results = student.viewAllResults();

                if (results.isEmpty()) {
                    System.out.println("No results found for this student.");
                } else {
                    System.out.println("\nResults for " + student.getName() + ":");
                    results.forEach((subject, grade) ->
                            System.out.println(subject + ": " + grade));
                }
            } else {
                System.out.println("Student not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error viewing results: " + e.getMessage());
        }
    }

    private void addOrUpdateStudentResult() {
        try {
            viewAllStudents();
            System.out.print("Enter student ID: ");
            String id = scanner.nextLine();

            Optional<Student> studentOpt = users.stream()
                    .filter(u -> u instanceof Student && u.getId().equals(id))
                    .map(u -> (Student) u)
                    .findFirst();

            if (studentOpt.isPresent()) {
                Student student = studentOpt.get();
                System.out.print("Enter subject: ");
                String subject = scanner.nextLine();
                System.out.print("Enter grade: ");
                double grade = Double.parseDouble(scanner.nextLine());

                try {
                    student.updateResult(subject, grade);
                } catch (IllegalArgumentException e) {
                    // If subject doesn't exist, add it
                    student.addResult(subject, grade);
                }

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Result updated successfully!");
            } else {
                System.out.println("Student not found with ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error updating result: " + e.getMessage());
        }
    }

    private void viewMyResults() {
        if (currentUser instanceof Student) {
            Student student = (Student) currentUser;
            Map<String, Double> results = student.viewAllResults();

            if (results.isEmpty()) {
                System.out.println("No results found.");
            } else {
                System.out.println("\nYour Results:");
                results.forEach((subject, grade) ->
                        System.out.println(subject + ": " + grade));
            }
        }
    }

    // Profile management
    private void viewProfile() {
        System.out.println("\nYour Profile:");
        System.out.println(currentUser);

        if (currentUser instanceof Student) {
            Student student = (Student) currentUser;
            System.out.println("Class: " + student.getClassName());
            System.out.println("Parent: " + student.getParentName());
        } else if (currentUser instanceof Teacher) {
            Teacher teacher = (Teacher) currentUser;
            System.out.println("Subject: " + teacher.getSubject());
            System.out.println("Salary: " + teacher.getSalary());
        }
    }

    private void updateProfile() {
        try {
            if (currentUser instanceof Student) {
                Student student = (Student) currentUser;
                System.out.print("Enter new name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) student.setName(name);

                System.out.print("Enter new password (leave blank to keep current): ");
                String password = scanner.nextLine();
                if (!password.isEmpty()) student.setPassword(password);

                System.out.print("Enter new class name (leave blank to keep current): ");
                String className = scanner.nextLine();
                if (!className.isEmpty()) student.setClassName(className);

                System.out.print("Enter new parent name (leave blank to keep current): ");
                String parentName = scanner.nextLine();
                if (!parentName.isEmpty()) student.setParentName(parentName);

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Profile updated successfully!");
            } else if (currentUser instanceof Teacher) {
                Teacher teacher = (Teacher) currentUser;
                System.out.print("Enter new name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) teacher.setName(name);

                System.out.print("Enter new password (leave blank to keep current): ");
                String password = scanner.nextLine();
                if (!password.isEmpty()) teacher.setPassword(password);

                System.out.print("Enter new subject (leave blank to keep current): ");
                String subject = scanner.nextLine();
                if (!subject.isEmpty()) teacher.setSubject(subject);

                System.out.print("Enter new salary (leave blank to keep current): ");
                String salaryStr = scanner.nextLine();
                if (!salaryStr.isEmpty()) teacher.setSalary(Double.parseDouble(salaryStr));

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Profile updated successfully!");
            } else if (currentUser instanceof Admin) {
                Admin admin = (Admin) currentUser;
                System.out.print("Enter new name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) admin.setName(name);

                System.out.print("Enter new password (leave blank to keep current): ");
                String password = scanner.nextLine();
                if (!password.isEmpty()) admin.setPassword(password);

                FileHandler.saveToText(users, USERS_FILE);
                System.out.println("Profile updated successfully!");
            }
        } catch (Exception e) {
            System.out.println("Error updating profile: " + e.getMessage());
        }
    }
    private void updateAdminProfile() {
        if (!(currentUser instanceof Admin)) {
            System.out.println("Access denied.");
            return;
        }

        Admin admin = (Admin) currentUser;
        System.out.println("\nCurrent Profile:");
        System.out.println("Name: " + admin.getName());
        System.out.println("Password: " + admin.getPassword());

        System.out.print("\nEnter new name (leave blank to keep current): ");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            admin.setName(newName);
        }

        System.out.print("Enter new password (leave blank to keep current): ");
        String newPassword = scanner.nextLine().trim();
        if (!newPassword.isEmpty()) {
            admin.setPassword(newPassword);
        }

        FileHandler.saveToText(users, USERS_FILE);
        System.out.println("Profile updated successfully!");
    }

    private void viewAdminProfile() {
        if (!(currentUser instanceof Admin)) {
            System.out.println("Access denied.");
            return;
        }

        Admin admin = (Admin) currentUser;
        System.out.println("\nAdmin Profile Details");
        System.out.println("---------------------");
        System.out.println("ID: " + admin.getId());
        System.out.println("Name: " + admin.getName());
        System.out.println("Role: " + admin.getRole());
        System.out.println("Password: " + "*******");  // Mask password for security
    }

    // Helper method to generate IDs
    private String generateId(String prefix) {
        long count = users.stream()
                .filter(u -> u.getId() != null && u.getId().startsWith(prefix))
                .count();
        return prefix + String.format("%03d", count + 1);
    }
}
