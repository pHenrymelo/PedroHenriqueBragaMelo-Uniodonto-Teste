package repository;

import model.Employee;
import model.Sector;

import java.util.*;

public final class EmployeeRepository {
    private static final EmployeeRepository instance = new EmployeeRepository();

    private final Map<Sector, List<Employee>> employeesBySector = new HashMap<>();
    private final Map<String, Sector> sectorsByCode = new HashMap<>();

    private EmployeeRepository() {}

    public static EmployeeRepository getInstance () {
        return instance;
    }

    public Map<Sector, List<Employee>> getEmployeesBySector() {
        return Collections.unmodifiableMap(this.employeesBySector);
    }

    public Sector findSectorByCode(String code) {
        return this.sectorsByCode.get(code.toUpperCase());
    }

    public void saveSector(Sector sector) {
        if (sector == null) return;

        this.sectorsByCode.put(sector.getCode(), sector);
        this.employeesBySector.putIfAbsent(sector, new ArrayList<>());
    }

    public void saveEmployee(Employee employee) {
        if (employee == null || employee.getSector() == null) return;

        Sector sector = employee.getSector();
        this.saveSector(sector);

        List<Employee> employeeList = this.employeesBySector.get(sector);
        employeeList.add(employee);
    }
}
