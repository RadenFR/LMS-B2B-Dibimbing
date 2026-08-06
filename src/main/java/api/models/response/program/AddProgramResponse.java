package api.models.response.program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AddProgramResponse {

    public Data data;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Data {
        public CreateDivision createDivision;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CreateDivision {

        public String id;

        public String code;

        public String name;

        public String description;

        @JsonProperty("__typename")
        public String typeName;
    }
}