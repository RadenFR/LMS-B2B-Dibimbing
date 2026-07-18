package api.service.program;

import api.client.GraphQlClient;
import io.restassured.response.Response;
import api.models.request.program.UpdateProgramVariable;
import api.models.response.program.UpdateProgramResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Map;

public class UpdateProgramService {

    public static ApiResponse<UpdateProgramResponse> updateProgram(String name, String description) {
        return updateProgram(
                "cca176a4-678f-414b-bac0-441faf111c79",
                name,
                description,
                "training",
                true
        );
    }

    public static ApiResponse<UpdateProgramResponse> updateProgram(
            String id,
            String title,
            String description,
            String type,
            boolean isSequential
    ) {
        String query = TestDataLoader.load("mutations/UpdateProgram.graphql");

        Map<String, Object> variables = UpdateProgramVariable.variables(
                id,
                title,
                description,
                type,
                isSequential
        );

        Response response = GraphQlClient.execute(query, variables);

        // Debug helper (boleh dihapus nanti)
        System.out.println(response.asPrettyString());

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(UpdateProgramResponse.class)
        );
    }
}
