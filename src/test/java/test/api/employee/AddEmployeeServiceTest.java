package test.api.employee;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.models.response.employee.AddEmployeeResponse;
import api.service.employee.AddEmployeeService;
import api.utils.ApiResponse;
import test.api.BaseAuthenticatedTest;

public class AddEmployeeServiceTest extends BaseAuthenticatedTest {

    @Test(groups = {"smoke"})
    public void addEmployeeSuccessfully() {
        ApiResponse<AddEmployeeResponse> response = AddEmployeeService.addEmployee(
                "Dyna",
                "12345",
                "dyna@gmail.com",
                "89765110001",
                "2a3d61cb-6aab-460a-95df-7465315e05e3",
                "Member",
                2,
                "Male",
                "1998-11-04T00:00:00.000Z",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561"
        );

        AddEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createEmployee.id);
    }

    @Test(groups = {"smoke"})
    public void addEmployeeFailed01() {
        ApiResponse<AddEmployeeResponse> response = AddEmployeeService.addEmployee(
                "Dyra",
                "23456",
                "dyna@gmail.com",
                "89765110002",
                "2a3d61cb-6aab-460a-95df-7465315e05e3",
                "Member",
                2,
                "Female",
                "1998-11-04T00:00:00.000Z",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561"
        );

        AddEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createEmployee.id);
    }

    @Test(groups = {"smoke"})
    public void addEmployeeFailed02() {
        ApiResponse<AddEmployeeResponse> response = AddEmployeeService.addEmployee(
                "Dyra",
                "23456",
                "dyna",
                "89765110002",
                "2a3d61cb-6aab-460a-95df-7465315e05e3",
                "Member",
                2,
                "Female",
                "1998-11-04T00:00:00.000Z",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561"
        );

        AddEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createEmployee.id);
    }

    @Test(groups = {"smoke"})
    public void addEmployeeFailed03() {
        ApiResponse<AddEmployeeResponse> response = AddEmployeeService.addEmployee(
                "Dyra",
                "23456",
                "dyra@gmail.com",
                "",
                "2a3d61cb-6aab-460a-95df-7465315e05e3",
                "Member",
                2,
                "Female",
                "1998-11-04T00:00:00.000Z",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561"
        );

        AddEmployeeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.createEmployee.id);
    }
}
