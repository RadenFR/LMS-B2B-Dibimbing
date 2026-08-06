package api.service.employee;

import api.client.GraphQlClient;
import api.models.request.employee.UpdateEmployeeVariable;
import api.models.response.employee.UpdateEmployeeResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;
import io.restassured.response.Response;

import java.util.Map;

public class UpdateEmployeeService {

    public static ApiResponse<UpdateEmployeeResponse> updateEmployee(
            String id,
            String name,
            String employeeId,
            String email,
            String phoneNumber,
            String divisionId,
            String employeeRole,
            int angkatanId,
            String gender,
            String dateOfBirth,
            String address,
            String nik,
            String npwp
    ) {

        String query = TestDataLoader.load("mutations/UpdateEmployee.graphql");

        Map<String, Object> variables = UpdateEmployeeVariable.variables(
                id,
                name,
                employeeId,
                email,
                phoneNumber,
                divisionId,
                employeeRole,
                angkatanId,
                gender,
                dateOfBirth,
                address,
                nik,
                npwp
        );

        Response response = GraphQlClient.execute(query, variables);

        System.out.println(response.asPrettyString());

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(UpdateEmployeeResponse.class)
        );
    }
}