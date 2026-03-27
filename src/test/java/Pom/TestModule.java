package Pom;

import org.testng.annotations.Test;

import Basic.OrangeBaseClass;
import com.crm.pom.*;

public class TestModule extends OrangeBaseClass {

    @Test
    public void mainTest() {

        Admin ad = new Admin(driver);
        ad.adminMenu().click();

        PIM pim = new PIM(driver);
        pim.pimMenu().click();

        Leave leave = new Leave(driver);
        leave.leaveMenu().click();
    }
}