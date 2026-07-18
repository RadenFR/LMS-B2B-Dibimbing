package test.api.employee;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.models.response.employee.AddEmployeeResponse;
import api.service.employee.AddEmployeeService;
import api.utils.ApiResponse;
import test.api.BaseAuthenticatedTest;

public class AddEmployeeTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void addEmployeeSuccessfully() {
        ApiResponse<AddEmployeeResponse> response = AddEmployeeService.addEmployee(
                "Fachrul",
                "12345",
                "fachrul@gmail.com",
                "89765110001",
                "",
                "Member",
                2,
                "Male",
                "",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561"
        );

        AddEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createEmployee.id);
    }
}
