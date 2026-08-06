package api.models.response.employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AddEmployeeResponse {

    public Data data;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Data {
        public CreateEmployee createEmployee;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CreateEmployee {

        public String id;
        public String name;
        public String employeeId;
        public String email;
        public String phoneNumber;
        public String divisionId;
        public String employeeRole;
        public Integer angkatanId;
        public String gender;
        public String dateOfBirth;
        public String address;
        public String nik;
        public String npwp;

        @JsonProperty("__typename")
        public String typeName;
    }
}