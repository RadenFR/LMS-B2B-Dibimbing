package api.models.request.program;

import java.util.HashMap;
import java.util.Map;

public class DeleteProgramVariable {

    public static Map<String, Object> variables(
            String id
    ) {
        // Wrap it in the variables map
        Map<String, Object> inputVariables = new HashMap<>();
        inputVariables.put("id", id);

        return inputVariables;
    }
}
