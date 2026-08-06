package test.api.employee;

import api.models.response.employee.AddEmployeeResponse;
import api.models.response.employee.UpdateEmployeeResponse;
import api.models.response.employee.DeleteEmployeeResponse;
import api.service.employee.AddEmployeeService;
import api.service.employee.UpdateEmployeeService;
import api.service.employee.DeleteEmployeeService;
import api.utils.ApiResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import test.api.BaseAuthenticatedTest;

public class EmployeeCrudTest extends BaseAuthenticatedTest {

    @Test(groups = {"api"})
    public void employeeCrudSuccessfully() {

        // ===========================
        // CREATE EMPLOYEE
        // ===========================
        ApiResponse<AddEmployeeResponse> addResponse =
                AddEmployeeService.addEmployee(
                        "Dyna",
                        "EMP001",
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

        Assert.assertEquals(addResponse.getStatusCode(), 200);

        AddEmployeeResponse addBody = addResponse.getResponseBody();

        Assert.assertNotNull(addBody.data.createEmployee.id);

        String employeeId = addBody.data.createEmployee.id;

        System.out.println("Employee ID : " + employeeId);

        // ===========================
        // UPDATE EMPLOYEE
        // ===========================
        ApiResponse<UpdateEmployeeResponse> updateResponse =
                UpdateEmployeeService.updateEmployee(
                        employeeId,
                        "Dyna Update",
                        "EMP001",
                        "dyna.update@gmail.com",
                        "89765110001",
                        "2a3d61cb-6aab-460a-95df-7465315e05e3",
                        "Employee",
                        2,
                        "Male",
                        "1998-11-04T00:00:00.000Z",
                        "Bandung",
                        "1234567890123451",
                        "0987654321234561"
                );

        Assert.assertEquals(updateResponse.getStatusCode(), 200);

        UpdateEmployeeResponse updateBody =
                updateResponse.getResponseBody();

        Assert.assertNotNull(updateBody.data.updateEmployee.id);

        Assert.assertEquals(
                updateBody.data.updateEmployee.id,
                employeeId
        );

        // ===========================
        // DELETE EMPLOYEE
        // ===========================
        ApiResponse<DeleteEmployeeResponse> deleteResponse =
                DeleteEmployeeService.deleteEmployee(employeeId);

        Assert.assertEquals(deleteResponse.getStatusCode(), 200);

        DeleteEmployeeResponse deleteBody =
                deleteResponse.getResponseBody();

        Assert.assertTrue(deleteBody.data.deleteEmployee);

        System.out.println("Employee CRUD Success");
    }
}