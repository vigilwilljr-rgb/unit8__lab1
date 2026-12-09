
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task1Test {

    @Test
    public void testGradeExceeds() {
        assertEquals("Exceeds", BuggyProgram.getGrade(95));
    }

    @Test
    public void testGradeMeets() {
        assertEquals("Meets", BuggyProgram.getGrade(85));
    }

    @Test
    public void testGradeDoesNotMeet() {
        assertEquals("Does Not Meet", BuggyProgram.getGrade(70));
    }
}
