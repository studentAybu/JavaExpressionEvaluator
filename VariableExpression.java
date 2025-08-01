public class VariableExpression extends Expression {

    private final String name;
    private final Expression rhs;

    public VariableExpression(String name, Expression rhs) {
        this.name = name;
        this.rhs = rhs;
        VariablePool.getInstance().put(this);
    }

    public String getName() {
        return name;
    }

    @Override
    public double evaluate() {
        return rhs.evaluate();
    }

    @Override
    public String toString() {
        return name + " = " + rhs.toString();
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.PRIMARY;
    }
}
