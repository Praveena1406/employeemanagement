package employeeapi.employee.mapper;

import com.swaggerexample.Swaggerex.model.EmployeeDto;
import employeeapi.employee.config.ModelMapperConfig;
import employeeapi.employee.entity.EmployeeEntity;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class EmployeeMapper {

    private final ModelMapper modelMapper;

    public EmployeeDto entityToDto(EmployeeEntity employeeEntity){
        return modelMapper.map(employeeEntity, EmployeeDto.class);
    }
    public EmployeeEntity dtoToEntity(EmployeeDto employeeDto){
        return modelMapper.map(employeeDto,EmployeeEntity.class);
    }
    public EmployeeEntity updateEntity(EmployeeDto employeeDto, EmployeeEntity employeeEntity){
       modelMapper.map(employeeDto,employeeEntity);
       return employeeEntity;
    }

}
