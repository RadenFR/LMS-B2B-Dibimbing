package test.api.program;

import api.models.response.program.UpdateProgramResponse;
import api.service.program.UpdateProgramService;
import api.utils.ApiResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import test.api.BaseAuthenticatedTest;

public class UpdateProgramServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void updateProgramSuccessfully() {
        ApiResponse<UpdateProgramResponse> response =
                UpdateProgramService.updateProgram(
                        "",
                        "Tester Program",
                        "Ini contoh tester");

        UpdateProgramResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.updateProgram.id);

    }
}