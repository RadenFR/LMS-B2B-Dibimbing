package api.models.request.program;

import java.util.HashMap;
import java.util.Map;

public class UpdateProgramVariable {

    public static Map<String, Object> variables(
            String id,
            String name,
            String description,
            String type,
            boolean isSequential
    ) {
        Map<String, Object> input = new HashMap<>();
        input.put("name", name);
        input.put("description", description);

        Map<String, Object> variables = new HashMap<>();
        variables.put("id", id);
        variables.put("input", input);

        return variables;
    }
}
