package api.service.program;

import api.client.GraphQlClient;
import api.models.request.program.DeleteProgramVariable;
import api.models.response.program.DeleteProgramResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;
import io.restassured.response.Response;

import java.util.Map;

public class DeleteProgramService {

    public static ApiResponse<DeleteProgramResponse> deleteDivision(String id) {

        String query = TestDataLoader.load("mutations/DeleteProgram.graphql");

        Map<String, Object> variables = DeleteProgramVariable.variables(id);

        System.out.println("===== DELETE DIVISION =====");
        System.out.println("Division ID : " + id);
        System.out.println("Variables   : " + variables);

        Response response = GraphQlClient.execute(query, variables);

        System.out.println(response.asPrettyString());

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                response.as(DeleteProgramResponse.class)
        );
    }
}