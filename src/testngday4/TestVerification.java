package testngday4;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestVerification {
    
    @Test
    public void test1(){
        try
        {
            Assert.assertTrue(1!=2);
            //System.out.println("Assertion true in Test 1");
            Assert.assertFalse(1>0);
            //System.out.println("Assertion Failed in Test 1");
            Assert.assertEquals("True", "Test case pass");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}