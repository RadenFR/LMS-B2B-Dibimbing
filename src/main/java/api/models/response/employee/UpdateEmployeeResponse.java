package api.models.response.employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public class UpdateEmployeeResponse {

    public Data data;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Data {
        public UpdateEmployee updateEmployee;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class UpdateEmployee {
        public String id;
    }
}