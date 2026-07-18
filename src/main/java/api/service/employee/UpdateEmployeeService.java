package api.service.employee;

import io.restassured.response.Response;
import api.client.GraphQlClient;
import api.models.request.employee.UpdateEmployeeVariable;
import api.models.response.employee.UpdateEmployeeResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Map;

public class UpdateEmployeeService {

    public static ApiResponse<UpdateEmployeeResponse> updateEmployee(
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

        // Load GraphQL mutation
        String query = TestDataLoader.load("mutations/UpdateEmployee.graphql");

        // Build variables (id DI LUAR input)
        Map<String, Object> variables = UpdateEmployeeVariable.variables(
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
                npwp,
                "70553a1e-07e2-4913-aa03-9d8db4fd0005");

        // Debugging (BEST PRACTICE)
        System.out.println("Query:");
        System.out.println(query);
        System.out.println("Variables:");
        System.out.println(variables);

        // Execute GraphQL
        Response response = GraphQlClient.execute(query, variables);

        // Wrap response
        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(UpdateEmployeeResponse.class)
        );
    }
}
