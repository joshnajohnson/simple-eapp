import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class EnrollmentServiceTest {

    EnrollmentService service = new EnrollmentService();

    @Test
    void testDuplicateEnrollment() {
        List<String> completed = Arrays.asList("JavaBasics");

        assertTrue(service.enroll("John", "AdvancedJava", completed));
        assertFalse(service.enroll("John", "AdvancedJava", completed)); // duplicate
    }

    @Test
    void testEligibilityValidation() {
        List<String> completed = new ArrayList<>();

        assertFalse(service.enroll("Mike", "AdvancedJava", completed)); // missing prerequisite
    }
}