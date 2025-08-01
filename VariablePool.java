import java.util.HashMap;
import java.util.Map;

public class VariablePool {
    private static final VariablePool instance = new VariablePool();
    private final Map<String, VariableExpression> variables = new HashMap<>();

    private VariablePool() {
    }

    public static VariablePool getInstance() {
        return instance;
    }

    /**
     * Adds a variable to the pool.
     * If the variable name already exists, throws an exception.
     *
     * @param v the VariableExpression to add
     */
    public void put(VariableExpression v) {
        if (variables.containsKey(v.getName())) {
            throw new IllegalArgumentException("Variable '" + v.getName() + "' is already defined. Each variable must be defined only once.");
        }
        variables.put(v.getName(), v);
    }

    /**
     * Returns the variable with the given name.
     *
     * @param name the variable name
     * @return the VariableExpression, or null if not found
     */
    public VariableExpression get(String name) {
        return variables.get(name);
    }

    /**
     * Returns all variables in the pool.
     *
     * @return a map of variable names to VariableExpressions
     */
    public Map<String, VariableExpression> getAll() {
        return variables;
    }
    public VariableExpression getOrThrow(String name) {
        VariableExpression v = get(name);
        if (v == null) throw new RuntimeException("Undefined variable: " + name);
        return v;
    }
    
    public void clear() {
        variables.clear();
    }
    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("VariablePool {\n");
        for (Map.Entry<String, VariableExpression> entry : variables.entrySet()) {
            try {
                sb.append("  ")
                  .append(entry.getKey())
                  .append(" = ")
                  .append(entry.getValue().evaluate())
                  .append(" (")
                  .append(entry.getValue().toString())
                  .append(")\n");
            } catch (Exception e) {
                sb.append("  ")
                  .append(entry.getKey())
                  .append(" = <error evaluating> (")
                  .append(entry.getValue().toString())
                  .append(")\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
