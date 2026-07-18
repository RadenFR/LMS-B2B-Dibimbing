package api.models.response.program;

public class AddProgramResponse {

    public Data data;

    public static class Data {
        public CreateDivision createDivision;
    }

    public static class CreateDivision {
        public String id;
    }
}
