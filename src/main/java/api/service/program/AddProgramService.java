package api.service.program;

import io.restassured.response.Response;
import api.models.response.program.AddProgramResponse;
import api.client.GraphQlClient;
import api.models.request.program.AddProgramVariable;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Map;

public class AddProgramService {

    public static ApiResponse<AddProgramResponse> addProgram(String name, String description) {
        return addProgram(
                name,
                description,
                "training",
                false
        );
    }

    public static ApiResponse<AddProgramResponse> addProgram(
            String name,
            String description,
            String type,
            boolean isSequential
    ) {
        String query = TestDataLoader.load("mutations/AddProgram.graphql");

        System.out.println("Query: " + query);

        Map<String, Object> variables = AddProgramVariable.variables(
                name,
                description
        );

        System.out.println("Variables: " + variables);

        Response response = GraphQlClient.execute(
                query,
                variables
        );

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(AddProgramResponse.class)
        );
    }
}
