package test.api.employee;

import api.models.response.employee.DeleteEmployeeResponse;
import api.models.response.program.DeleteProgramResponse;
import api.service.employee.DeleteEmployeeService;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.service.program.DeleteProgramService;
import test.api.BaseAuthenticatedTest;
import api.utils.ApiResponse;

public class DeleteEmployeeServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void deleteEmployeeSuccessfully() {

        ApiResponse<DeleteEmployeeResponse> response = DeleteEmployeeService.deleteEmployee();

        DeleteEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.deleteEmployee);
    }
}
