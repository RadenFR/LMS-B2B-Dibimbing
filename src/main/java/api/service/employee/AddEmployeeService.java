package api.service.employee;

import api.models.response.program.AddProgramResponse;
import io.restassured.response.Response;
import api.client.GraphQlClient;
import api.models.request.employee.AddEmployeeVariable;
import api.models.response.employee.AddEmployeeResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Date;
import java.util.Map;

public class AddEmployeeService {

    public static ApiResponse<AddEmployeeResponse> addEmployee(
            String name,
            String employeeId,
            String email,
            String phoneNumber,
            String divisionId,
            String employeeRole,
            int angkatan,
            String gender,
            String dateOfBirth,
            String address,
            String nik,
            String npwp) {
        String query = TestDataLoader.load("mutations/AddEmployee.graphql");

        Map<String, Object> variable = AddEmployeeVariable.variables(
                name,
                employeeId,
                email,
                phoneNumber,
                divisionId,
                employeeRole,
                angkatan,
                gender,
                dateOfBirth,
                address,
                nik,
                npwp
        );


        System.out.println("Query: " + query);
        System.out.println("Variables: " + variable);

        Response response = GraphQlClient.execute(
                query,
                variable
        );

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(AddEmployeeResponse.class)
        );
    }
}
