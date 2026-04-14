import java.util.*;

public class EnrollmentService {

    private Map<String, Set<String>> enrollments = new HashMap<>();
    private Map<String, List<String>> prerequisites = new HashMap<>();

    public EnrollmentService() {
        prerequisites.put("AdvancedJava", Arrays.asList("JavaBasics"));
    }

    public boolean enroll(String student, String course, List<String> completedCourses) {

        enrollments.putIfAbsent(student, new HashSet<>());

        // Duplicate check
        if (enrollments.get(student).contains(course)) {
            return false;
        }

        // Prerequisite check
        List<String> prereq = prerequisites.getOrDefault(course, new ArrayList<>());
        if (!completedCourses.containsAll(prereq)) {
            return false;
        }

        enrollments.get(student).add(course);
        return true;
    }

    // ✅ Add this (IMPORTANT for Docker)
    public static void main(String[] args) {
        System.out.println("Course Enrollment System Running...");
    }
}