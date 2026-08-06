package api.service.employee;

import api.client.GraphQlClient;
import api.models.request.employee.DeleteEmployeeVariable;
import api.models.response.employee.DeleteEmployeeResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;
import io.restassured.response.Response;

import java.util.Map;

public class DeleteEmployeeService {

    public static ApiResponse<DeleteEmployeeResponse> deleteEmployee(String id) {

        String query = TestDataLoader.load("mutations/DeleteEmployee.graphql");

        Map<String, Object> variables =
                DeleteEmployeeVariable.variables(id);

        Response response = GraphQlClient.execute(query, variables);

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(DeleteEmployeeResponse.class)
        );
    }
}