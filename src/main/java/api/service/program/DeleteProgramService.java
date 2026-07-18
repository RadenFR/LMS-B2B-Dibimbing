package api.service.program;

import api.client.GraphQlClient;
import api.models.request.program.DeleteProgramVariable;
import api.models.response.program.DeleteProgramResponse;
import io.restassured.response.Response;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

import java.util.Map;

public class DeleteProgramService {

    public static ApiResponse<DeleteProgramResponse> deleteDivision() {
        String query = TestDataLoader.load("mutations/DeleteProgram.graphql");

        Map<String, Object> variable = DeleteProgramVariable.variables(
                "cca176a4-678f-414b-bac0-441faf111c79"
        );

        System.out.println("Variables: " + variable);

        Response response = GraphQlClient.execute(
                query,
                variable
        );

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(DeleteProgramResponse.class)
        );
    }
}
