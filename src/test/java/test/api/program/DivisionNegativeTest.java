package test.api.program;

import api.models.response.program.AddProgramResponse;
import api.service.program.AddProgramService;
import api.utils.ApiResponse;
import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DivisionNegativeTest {

    @Test(groups = {"api"})
    public void addDivisionSuccessfullyWhenDescriptionIsEmpty() {

        ApiResponse<AddProgramResponse> response =
                AddProgramService.addProgram(
                        "Divisi tanpa deskripsi",
                        "");

        Assert.assertEquals(response.getStatusCode(), 200);

        AddProgramResponse body = response.getResponseBody();

        Assert.assertNotNull(body);
        Assert.assertNotNull(body.data);
        Assert.assertNotNull(body.data.createDivision);

        Assert.assertEquals(
                body.data.createDivision.name,
                "Divisi tanpa deskripsi"
        );

        Assert.assertEquals(
                body.data.createDivision.description,
                ""
        );
    }

    @Test(groups = {"api"})
    public void addDivisionSuccessfullyWhenNameIsEmpty() {

        ApiResponse<AddProgramResponse> response =
                AddProgramService.addProgram(
                        "",
                        "Divisi tanpa nama");

        Assert.assertEquals(response.getStatusCode(), 200);

        AddProgramResponse body = response.getResponseBody();

        Assert.assertNotNull(body);
        Assert.assertNotNull(body.data);
        Assert.assertNotNull(body.data.createDivision);

        Assert.assertEquals(
                body.data.createDivision.name,
                ""
        );

        Assert.assertEquals(
                body.data.createDivision.description,
                "Divisi tanpa nama"
        );
    }
}
