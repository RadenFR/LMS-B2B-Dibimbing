package test.api.employee;

import api.models.response.employee.UpdateEmployeeResponse;
import api.models.response.program.UpdateProgramResponse;
import api.service.employee.UpdateEmployeeService;
import api.service.program.UpdateProgramService;
import api.utils.ApiResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import test.api.BaseAuthenticatedTest;

public class UpdateEmployeeServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void updateEmployeeSuccessfully() {
        ApiResponse<UpdateEmployeeResponse> response =
                UpdateEmployeeService.updateEmployee(
                        "Raden Dyna",
                        "QA04",
                        "rdyna@gmail.com",
                        "89765110002",
                        "2a3d61cb-6aab-460a-95df-7465315e05e3",
                        "Employee",
                        3,
                        "Male",
                        "2000-08-22T00:00:00.000Z",
                        "Jln Moch Toha Gg Buah 01",
                        "1234567890123451",
                        "0987654321234561");

        UpdateEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.updateEmployee.id);

    }
}
