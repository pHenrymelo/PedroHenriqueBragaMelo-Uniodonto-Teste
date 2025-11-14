import factory.MockDataFactory;
import repository.EmployeeRepository;
import service.ReportService;

public class Main {
    public static void main(String[] args) {

        MockDataFactory.loadInitialData();

        EmployeeRepository employeeRepository = EmployeeRepository.getInstance();
        ReportService reportService = new ReportService(employeeRepository);

        System.out.println("Relatorio completo");
        reportService.printCompleteReport();

        System.out.println("===============================================================");
        System.out.println("Relatorio individual filtrando por setor");
        reportService.printReportForSector("TI");
    }
}