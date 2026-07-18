package api.service.employee;

import api.client.GraphQlClient;
import api.models.request.employee.DeleteEmployeeVariable;
import api.models.response.employee.DeleteEmployeeResponse;
import io.restassured.response.Response;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Map;

public class DeleteEmployeeService {

    public static ApiResponse<DeleteEmployeeResponse> deleteEmployee() {
        String query = TestDataLoader.load("mutations/DeleteEmployee.graphql");

        Map<String, Object> variable = DeleteEmployeeVariable.variables(
                "70553a1e-07e2-4913-aa03-9d8db4fd0005"
        );

        System.out.println("Variables: " + variable);

        Response response = GraphQlClient.execute(
                query,
                variable
        );

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(DeleteEmployeeResponse.class)
        );
    }
}
