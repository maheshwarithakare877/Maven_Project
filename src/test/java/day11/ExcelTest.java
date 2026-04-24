package day11;
import utils.ExcelUtils;
public class ExcelTest {

    public static void main(String[] args) throws Exception {

        // READ DATA
        String username =
                ExcelUtils.getData("Login",1,0);

        System.out.println(username);

        // WRITE DATA
        ExcelUtils.setData("Login",0,2,"Result");

        System.out.println("Data Written Successfully");
    }
}