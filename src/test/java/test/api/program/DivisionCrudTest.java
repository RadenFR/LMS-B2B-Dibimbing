package test.api.program;

import api.models.response.program.AddProgramResponse;
import api.models.response.program.DeleteProgramResponse;
import api.models.response.program.UpdateProgramResponse;
import api.service.program.AddProgramService;
import api.service.program.DeleteProgramService;
import api.service.program.UpdateProgramService;
import api.utils.ApiResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import test.api.BaseAuthenticatedTest;

public class DivisionCrudTest extends BaseAuthenticatedTest {

    @Test(groups = {"api"})
    public void divisionCrudSuccessfully() {

        // ==========================
        // CREATE DIVISION
        // ==========================
        ApiResponse<AddProgramResponse> addResponse =
                AddProgramService.addProgram(
                        "Ini contoh divisi baru",
                        "Deskripsi divisi baru");

        Assert.assertEquals(addResponse.getStatusCode(), 200);

        AddProgramResponse addBody = addResponse.getResponseBody();

        Assert.assertNotNull(addBody);
        Assert.assertNotNull(addBody.data);
        Assert.assertNotNull(addBody.data.createDivision);
        Assert.assertNotNull(addBody.data.createDivision.id);

        String divisionId = addBody.data.createDivision.id;

        System.out.println("Division ID : " + divisionId);

        // ==========================
        // UPDATE DIVISION
        // ==========================
        ApiResponse<UpdateProgramResponse> updateResponse =
                UpdateProgramService.updateProgram(
                        divisionId,
                        "Update Divisi baru",
                        "Division berhasil diupdate");

        Assert.assertEquals(updateResponse.getStatusCode(), 200);

        UpdateProgramResponse updateBody = updateResponse.getResponseBody();

        Assert.assertNotNull(updateBody);
        Assert.assertNotNull(updateBody.data);
        Assert.assertNotNull(updateBody.data.updateDivision);
        Assert.assertEquals(updateBody.data.updateDivision.id, divisionId);

        // ==========================
        // DELETE DIVISION
        // ==========================
        ApiResponse<DeleteProgramResponse> deleteResponse =
                DeleteProgramService.deleteDivision(divisionId);

        Assert.assertEquals(deleteResponse.getStatusCode(), 200);

        DeleteProgramResponse deleteBody = deleteResponse.getResponseBody();

        Assert.assertNotNull(deleteBody);
        Assert.assertNotNull(deleteBody.data);
        Assert.assertTrue(deleteBody.data.deleteDivision);

        System.out.println("CRUD Division Success");
    }
}