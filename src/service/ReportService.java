package service;

import model.Dependent;
import model.Employee;
import model.Sector;
import repository.EmployeeRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ReportService {
    private final EmployeeRepository employeeRepository;

    public ReportService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void printCompleteReport() {

        System.out.println("----------[Relatorio]----------");
        Map<Sector, List<Employee>> employeesBySector = employeeRepository.getEmployeesBySector();

        List<Map.Entry<Sector, List<Employee>>> sortedSectorEntries = new ArrayList<>(employeesBySector.entrySet());

        sortedSectorEntries.sort(Comparator.comparing(entry -> entry.getKey().getCode()));

        for (Map.Entry<Sector, List<Employee>> entry : sortedSectorEntries) {
            printSingleSectorBlock(entry.getKey(), entry.getValue());

        }

        System.out.println("------------------------------");

    }

    public void printReportForSector(String sectorCode) {
        System.out.println("[Relatório para o Setor: " + sectorCode.toUpperCase() + "]");
        Sector sector = employeeRepository.findSectorByCode(sectorCode);
        if (sector == null) {
            System.out.println("ERRO: Não há setor correspondente ao código:" + sectorCode);
            System.out.println("------------------------------");
            return;
        }

        List<Employee> employees = employeeRepository.getEmployeesBySector().get(sector);
        printSingleSectorBlock(sector, employees);
        System.out.println("------------------------------");
    }

    private void printSingleSectorBlock(Sector sector, List<Employee> employees){
        if (employees == null) {
            employees = new ArrayList<>();
        }

        System.out.println("=========================");
        System.out.println("Setor: " + sector.getDescription());
        System.out.println("Total de Funcionários: " + employees.size());
        System.out.println("-------------------------");

        employees.sort(Comparator.comparing(Employee::getName));

        if (employees.isEmpty()) {
            System.out.println(" - Nenhum funcionário alocado neste setor.");
        } else {
            for (Employee employee : employees) {
                System.out.println("- Funcionário: " + employee.getName() + "(Matricula: " + employee.getEnrollment() + ")");

                List<Dependent> dependents = employee.getDependents();

                if (dependents.isEmpty()){
                    System.out.println("Não possui dependentes.");
                } else {
                    System.out.println(" * Dependentes: ");
                    for (Dependent dependent : dependents) {
                        System.out.println(" - " + dependent.getName() + "(Nascido em: " + dependent.getBornDate() + ")");
                    }
                }
            }
        }


    }
}
