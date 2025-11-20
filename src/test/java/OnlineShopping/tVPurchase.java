package OnlineShopping;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class tVPurchase {

    static long start;

    @BeforeClass
    // Browser launch
    public static void browserLaunch() {
        System.out.println("Browser Launch");
    }

    @AfterClass
    // Browser quit
    public static void browserQuit() {
        System.out.println("Quit");
    }

    @BeforeMethod
    public void startTime() {
        start = System.currentTimeMillis();
        System.out.println("Before Method");
    }

    @AfterMethod
    public void endTime() {
        long end = System.currentTimeMillis();
        System.out.println("Running time: " + (end - start) + " ms");
    }

    @Test (priority=6)
    // Test method example
    public void Creditcard () {
        System.out.println("Creditcard");
    }
    
    @Test  (priority=5)
    public void UPI() {
        System.out.println("UPI");
    }
    
    @Test (priority=8)
    public void debitCard() {
        System.out.println("debitCard");
    }
    @Test (priority=7)
    public void COD() {
        System.out.println("COD");
    }
}