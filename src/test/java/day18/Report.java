package day18;
import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.xml.XmlSuite;
import java.util.List;

public class Report implements IReporter {

    public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {

        System.out.println("Custom Report Generated");

        for (ISuite suite : suites) {
            System.out.println("Suite Name: " + suite.getName());
        }
    }
}
