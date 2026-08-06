package api.models.request.employee;

import java.util.HashMap;
import java.util.Map;

public class UpdateEmployeeVariable {

    public static Map<String, Object> variables(
            String id,
            String name,
            String employeeId,
            String email,
            String phoneNumber,
            String divisionId,
            String employeeRole,
            int angkatanId,
            String gender,
            String dateOfBirth,
            String address,
            String nik,
            String npwp
    ) {

        Map<String, Object> input = new HashMap<>();
        input.put("name", name);
        input.put("employeeId", employeeId);
        input.put("email", email);
        input.put("phoneNumber", phoneNumber);
        input.put("divisionId", divisionId);
        input.put("employeeRole", employeeRole);
        input.put("angkatanId", angkatanId);
        input.put("gender", gender);
        input.put("dateOfBirth", dateOfBirth);
        input.put("address", address);
        input.put("nik", nik);
        input.put("npwp", npwp);

        Map<String, Object> variables = new HashMap<>();
        variables.put("id", id);
        variables.put("input", input);

        return variables;
    }
}