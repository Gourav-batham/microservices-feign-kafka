package sample.feignclient.employeeservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import sample.feignclient.employeeservice.response.AddressResponse;
import sample.feignclient.employeeservice.entitiy.Employee;
import sample.feignclient.employeeservice.feignclient.AddressClient;
import sample.feignclient.employeeservice.repository.EmployeeRepo;
import org.modelmapper.ModelMapper;
import sample.feignclient.employeeservice.response.EmployeeResponse;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private ModelMapper mapper;

//    public EmployeeResponse getEmployeeById(int id) {
//        Optional<Employee> employee = employeeRepo.findById(id);
//        EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);
//        return employeeResponse;
//    }

    // Spring will create the implementation
    // for this class
    // and will inject the bean here (proxy)
    @Autowired
    private AddressClient addressClient;

    public EmployeeResponse getEmployeeById(int id) {

        Optional<Employee> employee = employeeRepo.findById(id);
        EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);

        // Using FeignClient
        ResponseEntity<AddressResponse> addressResponse = addressClient.getAddressByEmployeeId(id);
        employeeResponse.setAddressResponse(addressResponse.getBody());

        return employeeResponse;
    }

}
