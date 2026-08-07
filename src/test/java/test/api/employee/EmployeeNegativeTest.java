package test.api.employee;

import api.models.response.employee.AddEmployeeResponse;
import api.service.employee.AddEmployeeService;
import api.utils.ApiResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeNegativeTest {

    @Test(groups = {"api"})
    public void addEmployeeSuccessfullyWhenEmployeeIdIsDuplicate() {

        ApiResponse<AddEmployeeResponse> response =
                AddEmployeeService.addEmployee(
                        "Raden Tiga",
                        "EMP001",
                        "radentiga@gmail.com",
                        "89765110001",
                        "2a3d61cb-6aab-460a-95df-7465315e05e3",
                        "Member",
                        2,
                        "Male",
                        "1998-11-04T00:00:00.000Z",
                        "Bandung",
                        "1234567890123999",
                        "0987654321234999"
                );

        Assert.assertEquals(response.getStatusCode(), 200);

        AddEmployeeResponse body = response.getResponseBody();

        Assert.assertNotNull(body);
        Assert.assertNotNull(body.data);
        Assert.assertNotNull(body.data.createEmployee);

        System.out.println("Employee berhasil dibuat walaupun Employee ID duplikat.");
    }

    @Test(groups = {"api"})
    public void addEmployeeSuccessfullyWhenEmailFormatIsInvalid() {

        ApiResponse<AddEmployeeResponse> response =
                AddEmployeeService.addEmployee(
                        "Raden Dyra",
                        "EMP002",
                        "dynagmail.com",
                        "89765110002",
                        "2a3d61cb-6aab-460a-95df-7465315e05e3",
                        "Member",
                        2,
                        "Male",
                        "1998-11-04T00:00:00.000Z",
                        "Bandung",
                        "1234567890123555",
                        "0987654321234555"
                );

        Assert.assertEquals(response.getStatusCode(), 200);

        AddEmployeeResponse body = response.getResponseBody();

        Assert.assertNotNull(body);
        Assert.assertNotNull(body.data);
        Assert.assertNotNull(body.data.createEmployee);

        System.out.println("Employee berhasil dibuat walaupun format email tidak valid.");
    }

    @Test(groups = {"api"})
    public void addEmployeeFailedWhenEmailAlreadyExists() {

        ApiResponse<AddEmployeeResponse> response =
                AddEmployeeService.addEmployee(
                        "Duplicate Email",
                        "EMP200",
                        "dyna@gmail.com",
                        "89765110022",
                        "2a3d61cb-6aab-460a-95df-7465315e05e3",
                        "Member",
                        2,
                        "Male",
                        "1998-11-04T00:00:00.000Z",
                        "Bandung",
                        "1234567890123666",
                        "0987654321234666"
                );

        Assert.assertEquals(response.getStatusCode(), 200);

        AddEmployeeResponse body = response.getResponseBody();

        Assert.assertNotNull(body);
        Assert.assertNotNull(body.data);
        Assert.assertNotNull(body.data.createEmployee);

        System.out.println("Employee berhasil dibuat walaupun email duplikat");
    }
}
