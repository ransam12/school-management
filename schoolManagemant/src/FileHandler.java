import java.io.*;
import java.util.*;

public class FileHandler {
    // Save users to plain text file with improved error handling
    public static void saveToText(List<User> users, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (User user : users) {
                try {
                    if (user instanceof Student) {
                        Student student = (Student) user;
                        writer.println(String.join("|",
                                escapePipe(student.getId()),
                                escapePipe(student.getName()),
                                escapePipe(student.getPassword()),
                                escapePipe(student.getRole()),
                                escapePipe(student.getClassName()),
                                escapePipe(student.getParentName()),
                                formatResults(student.viewAllResults())
                        ));
                    } else if (user instanceof Teacher) {
                        Teacher teacher = (Teacher) user;
                        writer.println(String.join("|",
                                escapePipe(teacher.getId()),
                                escapePipe(teacher.getName()),
                                escapePipe(teacher.getPassword()),
                                escapePipe(teacher.getRole()),
                                escapePipe(teacher.getSubject()),
                                String.valueOf(teacher.getSalary())
                        ));
                    } else if (user instanceof Admin) {
                        writer.println(String.join("|",
                                escapePipe(user.getId()),
                                escapePipe(user.getName()),
                                escapePipe(user.getPassword()),
                                escapePipe(user.getRole())
                        ));
                    }
                } catch (Exception e) {
                    System.err.println("Error saving user " + user.getId() + ": " + e.getMessage());
                }
            }
            writer.flush();
        } catch (IOException e) {
            System.err.println("Critical error saving to file: " + e.getMessage());
        }
    }

    // Load users from plain text file with robust validation
    public static List<User> loadFromText(String filename) {
        List<User> users = new ArrayList<>();

        // Return empty list if file doesn't exist
        if (!new File(filename).exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    if (line.trim().isEmpty()) continue;

                    String[] parts = line.split("\\|", -1); // Keep empty values
                    if (parts.length < 4) {
                        throw new IllegalArgumentException("Invalid user record - missing fields");
                    }

                    String role = parts[3].trim();
                    switch (role) {
                        case "student":
                            if (parts.length < 7) {
                                throw new IllegalArgumentException("Student record incomplete");
                            }
                            Student student = new Student(
                                    unescapePipe(parts[1]),
                                    unescapePipe(parts[2]),
                                    unescapePipe(parts[4]),
                                    unescapePipe(parts[5])
                            );
                            student.setId(unescapePipe(parts[0]));
                            if (parts.length > 6 && !parts[6].trim().isEmpty()) {
                                parseResults(student, parts[6]);
                            }
                            users.add(student);
                            break;

                        case "teacher":
                            if (parts.length < 6) {
                                throw new IllegalArgumentException("Teacher record incomplete");
                            }
                            Teacher teacher = new Teacher(
                                    unescapePipe(parts[1]),
                                    unescapePipe(parts[2]),
                                    unescapePipe(parts[4]),
                                    Double.parseDouble(parts[5])
                            );
                            teacher.setId(unescapePipe(parts[0]));
                            users.add(teacher);
                            break;

                        case "admin":
                            Admin admin = new Admin(
                                    unescapePipe(parts[1]),
                                    unescapePipe(parts[2])
                            );
                            admin.setId(unescapePipe(parts[0]));
                            users.add(admin);
                            break;

                        default:
                            throw new IllegalArgumentException("Unknown role: " + role);
                    }
                } catch (Exception e) {
                    System.err.printf("Error on line %d: %s | Line: %s%n",
                            lineNumber, e.getMessage(), line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return users;
    }

    // Helper method to format results map
    private static String formatResults(Map<String, Double> results) {
        if (results == null || results.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        for (Map.Entry<String, Double> entry : results.entrySet()) {
            sb.append(escapePipe(entry.getKey()))
                    .append("=")
                    .append(entry.getValue())
                    .append(", ");
        }
        // Remove trailing comma and space
        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("}");
        return sb.toString();
    }

    // Helper method to parse results string
    private static void parseResults(Student student, String resultsStr) {
        if (resultsStr == null || resultsStr.trim().isEmpty() || resultsStr.equals("{}")) {
            return;
        }

        String content = resultsStr.trim().substring(1, resultsStr.length() - 1);
        if (content.isEmpty()) {
            return;
        }

        for (String entry : content.split(", ")) {
            try {
                String[] keyValue = entry.split("=");
                if (keyValue.length == 2) {
                    student.addResult(
                            unescapePipe(keyValue[0]),
                            Double.parseDouble(keyValue[1])
                    );
                }
            } catch (Exception e) {
                System.err.println("Error parsing result entry: " + entry);
            }
        }
    }

    // Escape pipe characters in data
    private static String escapePipe(String input) {
        if (input == null) return "";
        return input.replace("|", "\\|");
    }

    // Unescape pipe characters in data
    private static String unescapePipe(String input) {
        if (input == null) return "";
        return input.replace("\\|", "|");
    }
}