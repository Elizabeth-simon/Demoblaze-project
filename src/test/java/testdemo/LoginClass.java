package testdemo;

import org.testng.annotations.Test;

import basepkg.Demobase;
import utensils.ExcelUtils;

public class LoginClass extends Demobase {

    @Test
    public void loginTest() throws Exception {

        String xl = "C:\\Users\\bency\\OneDrive\\Desktop\\cursor\\Book1.xlsx";
        String sheet = "Sheet1";

        int rowcount = ExcelUtils.getRowCount(xl, sheet);

        for (int i = 1; i <= rowcount; i++) {

            String username = ExcelUtils.getCellValue(xl, sheet, i, 0);
            String pwd = ExcelUtils.getCellValue(xl, sheet, i, 1);

            System.out.println("username = " + username);
            System.out.println("password = " + pwd);

            
            driver.get("https://www.demoblaze.com/");

            lp.loginclick();
            lp.loginpage(username, pwd);
            lp.loginbtn();
            lp.loginalert();

            Thread.sleep(2000);
        }

    }

}
