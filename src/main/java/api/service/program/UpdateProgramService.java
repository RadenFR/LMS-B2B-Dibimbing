package api.service.program;

import api.client.GraphQlClient;
import api.models.request.program.UpdateProgramVariable;
import api.models.response.program.UpdateProgramResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;
import io.restassured.response.Response;

import java.util.Map;

public class UpdateProgramService {

    public static ApiResponse<UpdateProgramResponse> updateProgram(
            String id,
            String name,
            String description
    ) {
        return updateProgram(
                id,
                name,
                description,
                "training",
                true
        );
    }

    public static ApiResponse<UpdateProgramResponse> updateProgram(
            String id,
            String name,
            String description,
            String type,
            boolean isSequential
    ) {

        String query = TestDataLoader.load("mutations/UpdateProgram.graphql");

        Map<String, Object> variables = UpdateProgramVariable.variables(
                id,
                name,
                description,
                type,
                isSequential
        );

        Response response = GraphQlClient.execute(query, variables);

        System.out.println(response.asPrettyString());

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(UpdateProgramResponse.class)
        );
    }
}