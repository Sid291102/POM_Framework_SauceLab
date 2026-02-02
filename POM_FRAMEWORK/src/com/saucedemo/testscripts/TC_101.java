package com.saucedemo.testscripts;

import org.testng.annotations.Test;
import com.saucedemo.pages.*;
import com.saucedemo.utility.BaseClass;

public class TC_101 {

    @Test
    public void tc101() {

        BaseClass.OpenedApplication();

        VerifyTitle_page vt =
                new VerifyTitle_page(BaseClass.driver);
        vt.verifyTitle("Swag Labs");

        Login_page lp =
                new Login_page(BaseClass.driver);
        lp.login();

        Logout_page lg =
                new Logout_page(BaseClass.driver);
        lg.logout();

        BaseClass.ClosedApplication();
    }
}
