package test.api.program;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.models.response.program.AddProgramResponse;
import api.service.program.AddProgramService;
import test.api.BaseAuthenticatedTest;
import api.utils.ApiResponse;

public class AddProgramServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void addProgramSuccessfully() {
        ApiResponse<AddProgramResponse> response = AddProgramService.addProgram(
                "Tester Program Baru",
                "Ini contoh Tester"
        );

        AddProgramResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createDivision);
    }

    @Test(groups = {"smoke"})
    public void failedAddProgram() {
        ApiResponse<AddProgramResponse> response = AddProgramService.addProgram(
                "Program tanpa deskripsi",
                ""
        );

        AddProgramResponse responseBody = response.getResponseBody();
        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);
        System.out.println("Errors: " + responseBody);

        Assert.assertEquals(statusCode, 400);
    }
}
