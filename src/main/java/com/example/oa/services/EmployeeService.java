import com.example.oa.models.Employee;
import com.example.oa.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * EmployeeService class to handle business logic related to employees.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Retrieves all employees from the database.
     *
     * @return A list of all employees.
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Finds an employee by their ID.
     *
     * @param id The ID of the employee to find.
     * @return An Optional containing the employee if found, or empty if not.
     */
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    /**
     * Saves a new employee to the database.
     *
     * @param employee The employee to save.
     * @return The saved employee.
     */
    @Transactional
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Updates an existing employee in the database.
     *
     * @param id The ID of the employee to update.
     * @param employeeDetails The details to update.
     * @return The updated employee.
     */
    @Transactional
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeDetails.getFirstName());
                    employee.setLastName(employeeDetails.getLastName());
                    employee.setEmail(employeeDetails.getEmail());
                    employee.setDepartment(employeeDetails.getDepartment());
                    return employeeRepository.save(employee);
                }).orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    /**
     * Deletes an employee from the database.
     *
     * @param id The ID of the employee to delete.
     */
    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
```

This code defines a service layer class for managing employee data in a Spring Boot application. The `EmployeeService` class uses dependency injection to include an `EmployeeRepository` for data access. It provides methods to handle common CRUD operations such as creating, reading, updating, and deleting employee records. Each method is annotated with `@Transactional` where necessary to ensure data integrity across multiple operations.