package api.models.response.program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateProgramResponse {

    public Data data;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Data {
        public UpdateDivision updateDivision;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class UpdateDivision {

        public String id;

        @JsonProperty("__typename")
        public String typeName;
    }
}