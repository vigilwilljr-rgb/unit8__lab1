
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task3Test {

    @Test
    public void testSumRangeNormalOrder() {
        assertEquals(15, BuggyProgram.sumRange(1, 5));
    }

    @Test
    public void testSumRangeReverseOrder() {
        assertEquals(15, BuggyProgram.sumRange(5, 1));
    }

    @Test
    public void testSumRangeSameNumber() {
        assertEquals(5, BuggyProgram.sumRange(5, 5));
    }
}
