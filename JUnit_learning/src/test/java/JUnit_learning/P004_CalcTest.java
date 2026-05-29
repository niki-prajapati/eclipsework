package JUnit_learning;


import org.junit.Test;
import static org.junit.Assert.assertEquals;




public class P004_CalcTest {
	@Test
	public void addTest() {
		Calc c = new Calc();
		int actual = c.add(12, 34);
		int expected = 30;
		assertEquals(expected, actual);
	}
}
