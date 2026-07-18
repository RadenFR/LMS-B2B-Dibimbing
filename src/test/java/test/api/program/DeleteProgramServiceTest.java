package test.api.program;

import api.models.response.program.DeleteProgramResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.service.program.DeleteProgramService;
import test.api.BaseAuthenticatedTest;
import api.utils.ApiResponse;

public class DeleteProgramServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void deleteProgramSuccessfully() {

        ApiResponse<DeleteProgramResponse> response = DeleteProgramService.deleteDivision();

        DeleteProgramResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.deleteDivision);
    }
}
