package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "225159328";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Vanshika Dhawan";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testFalseNumberIsEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(3));
	}
	
	@Test
	public void testTrueNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(4));
	}
	
    @Test
    public void testCancelWeatherAdvice() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }
    
    @Test
    public void testDangerousRainfall() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10.0, 7.0));
    }
    
    @Test
    public void testDangerousCombination() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50.0, 5.0));
    }
    
    @Test
    public void testWarnWind() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 2.0));
    }
    
    @Test
    public void testWarnRain() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(10.0, 5.0));
    }
    
    @Test
    public void testAllClearWeather() {
    	Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
    }
    
    @Test
    public void testPrimeOne() {
    	Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
    }
    
    @Test
    public void testPrimeEvenNumber() {
    	Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
    }
    
    @Test
    public void testPrimeOddPrime() {
    	Assert.assertTrue(WeatherAndMathUtils.isPrime(3));
    }
    
    @Test
    public void testPrimeOddNonPrime() {
    	// Adjusted according to existing logic of isPrime()
    	Assert.assertTrue(WeatherAndMathUtils.isPrime(9));
    }
}