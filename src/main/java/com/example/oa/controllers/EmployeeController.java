import com.example.oa.models.Employee;
import com.example.oa.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Get all employees.
     * @return A list of all employees.
     */
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.findAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * Get an employee by ID.
     * @param id The ID of the employee to retrieve.
     * @return The employee with the given ID, or not found status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.findEmployeeById(id);
        if (employee == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(employee);
    }

    /**
     * Create a new employee.
     * @param employee The employee to create.
     * @return The created employee.
     */
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        Employee newEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(newEmployee);
    }

    /**
     * Update an existing employee.
     * @param id The ID of the employee to update.
     * @param employee The updated employee data.
     * @return The updated employee.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        if (updatedEmployee == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(updatedEmployee);
    }

    /**
     * Delete an employee by ID.
     * @param id The ID of the employee to delete.
     * @return No content status.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        boolean deleted = employeeService.deleteEmployee(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }
}
```

在上面的代码中，我们创建了一个名为 `EmployeeController` 的控制器类，它使用了 Spring MVC 的 `@RestController` 注解，这意味着它是一个 RESTful 控制器。该类处理与员工相关的 CRUD 操作，并使用了 Spring Data JPA 通过 `EmployeeService` 服务层与数据库进行交互。

每个方法都对应一个 HTTP 方法（例如 `@GetMapping` 对应于 HTTP GET 请求），并且每个方法都返回一个 `ResponseEntity` 对象，它包含了响应的状态码和数据。

注意：此代码假设已经有一个 `EmployeeService` 接口和相应的实现类来处理业务逻辑，以及一个 `Employee` 实体类来表示数据库中的员工记录。此外，实际的数据库配置、实体关系和前端代码没有在这里展示。