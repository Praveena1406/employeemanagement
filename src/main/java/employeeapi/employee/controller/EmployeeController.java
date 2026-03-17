package employeeapi.employee.controller;

import com.swaggerexample.Swaggerex.api.EmployeeApi;
import com.swaggerexample.Swaggerex.model.EmployeeDto;
import employeeapi.employee.repository.EmployeeRepository;
import employeeapi.employee.service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor

public class EmployeeController implements EmployeeApi  {

    @Autowired
    private final EmployeeService employeeService;

    @Override
    public ResponseEntity<String> addEmployee(EmployeeDto employeeDto) {
        return employeeService.addEmployee(employeeDto);
    }

    @Override
    public ResponseEntity<String> deleteEmployee(String id) {
        return employeeService.deleteEmployee(id);
    }

//    @Override
//    public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
//        return employeeService.getAllEmployee();
//    }

    @Override
    public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
        return employeeService.getAllEmployee();
    }

    @Override
    public ResponseEntity<EmployeeDto> getEmployee(String id) {
        return employeeService.getEmployee(id);
    }

    @Override
    public ResponseEntity<String> updateEmployee(String id, EmployeeDto employeeDto) {
        return employeeService.updateEmployee(id,employeeDto);
    }
}
