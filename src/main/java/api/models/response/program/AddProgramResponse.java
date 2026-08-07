package api.models.response.program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AddProgramResponse {

    public Data data;
    public List<GraphQLError> errors;   // <-- HARUS ADA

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
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GraphQLError {
        public String message;
        public String path;
    }
}