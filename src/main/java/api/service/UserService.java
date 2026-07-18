package api.service;

import io.restassured.response.Response;
import api.client.GraphQlClient;
import api.models.response.user.MeResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

public class UserService {

    public static ApiResponse<MeResponse> getMe() {
        String query = TestDataLoader.load("querys/Me.graphql");

        Response response = GraphQlClient.execute(query);

        MeResponse meResponse = response.as(MeResponse.class);

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                meResponse
        );
    }
}
