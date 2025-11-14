package factory;

import model.Dependent;
import model.Employee;
import model.Sector;
import repository.EmployeeRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MockDataFactory {

    public static void loadInitialData() {
        EmployeeRepository employeeRepository = EmployeeRepository.getInstance();

        Map<String, Sector> sectors = createSectors();
        List<Employee> employees = createEmployees(sectors);

        saveData(employeeRepository, sectors, employees);

        System.out.println("[MockDataFactory] Dados iniciais carregados.");
    }

    private static Map<String, Sector> createSectors() {
        Map<String, Sector> sectors = new HashMap<>();

        sectors.put("TI", new Sector("TI", "Setor de Tecnologia da Informação que lida com a parte técnica do negocio."));
        sectors.put("RH", new Sector("RH", "Setor de Recursos Humanos que lida com a parte humana do negocio."));
        sectors.put("FINANCEIRO", new Sector("FINANCEIRO", "Setor de Recursos Financeiros que lida com a parte contábil do negocio"));

        return sectors;
    }

    private static List<Employee> createEmployees(Map<String, Sector> sectors) {
        List<Employee> employees = new ArrayList<>();

        Dependent dependentPedro1 = new Dependent("Tobias Wilson", LocalDate.of(2018, 4, 10));
        Dependent dependentThyara1 = new Dependent("Pandora", LocalDate.of(2023, 6, 12));
        Dependent dependentThyara2 = new Dependent("Perseu", LocalDate.of(2024, 11, 25));

        employees.add(new Employee(
                "Pedro Melo",
                LocalDate.of(2004, 11, 25),
                552518,
                sectors.get("TI"),
                List.of(dependentPedro1)
        ));

        employees.add(new Employee(
                "Gabriela Moura",
                LocalDate.of(2003, 1, 3),
                333333,
                sectors.get("TI"),
                new ArrayList<>()
        ));

        employees.add(new Employee(
                "Thyara Castro",
                LocalDate.of(1995, 3, 4),
                888888,
                sectors.get("RH"),
                List.of(dependentThyara1, dependentThyara2)
        ));

        employees.add(new Employee(
                "Henrique Viana",
                LocalDate.of(2004, 10, 27),
                999999,
                sectors.get("FINANCEIRO"),
                new ArrayList<>()
        ));

        employees.add(new Employee(
                "Eduardo Barroso",
                LocalDate.of(2005, 3, 16),
                111111,
                sectors.get("FINANCEIRO"),
                new ArrayList<>()
        ));

        return employees;
    }

    private static void saveData(EmployeeRepository repository, Map<String, Sector> sectors, List<Employee> employees) {
        for (Sector sector : sectors.values()) {
            repository.saveSector(sector);
        }
        for (Employee employee : employees) {
            repository.saveEmployee(employee);
        }
    }
}
