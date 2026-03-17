package employeeapi.employee.service;


import com.swaggerexample.Swaggerex.model.EmployeeDto;
import employeeapi.employee.entity.EmployeeEntity;
import employeeapi.employee.mapper.EmployeeMapper;
import employeeapi.employee.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;


    public ResponseEntity<String> addEmployee(EmployeeDto employeeDto){

        EmployeeEntity employeeEntity = EmployeeEntity.builder()
                .name(employeeDto.getName())
                .dept(employeeDto.getDept())
                .build();

        // Using Modelmapper
//        EmployeeEntity employeeEntity = employeeMapper.dtoToEntity(employeeDto);

        employeeRepository.save(employeeEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body("Employee Created");
    }

    public ResponseEntity<String> deleteEmployee(String id){

        if(employeeRepository.existsById(id)){
            employeeRepository.deleteById(id);
            return ResponseEntity.ok("Employeee Deleted");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
        }
    }

//    public ResponseEntity<String> updateEmployee(String id, EmployeeDto employeeDto) {
//        EmployeeEntity employeeEntity = employeeRepository.findById(id)
//                .orElseThrow(()->new RuntimeException("Employee not found"));
//
//        EmployeeEntity updatedEmployeeEntity = EmployeeEntity.builder()
//                .id(employeeEntity.getId())
//                .name(employeeDto.getName())
//                .dept(employeeDto.getDept())
//                .build();
//
//        employeeRepository.save(updatedEmployeeEntity);
//        return ResponseEntity.ok("Employee updated successfully");
//    }

    public ResponseEntity<EmployeeDto> getEmployee(String id) {

        EmployeeEntity employeeEntity = employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Employee not found"));

        EmployeeDto employeeDto = employeeMapper.entityToDto(employeeEntity);
        return ResponseEntity.ok(employeeDto);
    }

    public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
        List<EmployeeEntity> employeeEntity = employeeRepository.findAll();

        List<EmployeeDto> employeeDtoList = employeeEntity.stream()
                .map(employeeMapper::entityToDto)
                .toList();

        return ResponseEntity.ok(employeeDtoList);
    }

    public ResponseEntity<String> updateEmployee(String id, EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found"));

        EmployeeEntity updateEmployeeEntity = employeeMapper.updateEntity(employeeDto,employeeEntity);

        employeeRepository.save(updateEmployeeEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body("Employee updated successfully");
    }


//    public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
//        List<EmployeeEntity> employeeEntity = employeeRepository.findAll();
//
//        List<EmployeeDto> employeeDtoList = employeeEntity.stream()
//                .map(employee->employeeMapper.entityToDto(employee))
//                .toList();
//        return ResponseEntity.ok(employeeDtoList);
//
//    }


}

