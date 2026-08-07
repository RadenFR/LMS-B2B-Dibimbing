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


        Response response = GraphQlClient.execute(query, variable);

        System.out.println("========== STATUS ==========");
        System.out.println(response.getStatusCode());

        System.out.println("========== RESPONSE ==========");
        System.out.println(response.asPrettyString());

        AddEmployeeResponse body = response.as(AddEmployeeResponse.class);

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                body
        );
    }
}
