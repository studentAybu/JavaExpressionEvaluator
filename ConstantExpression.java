public class ConstantExpression extends Expression {
    private final double value;

    public ConstantExpression(double value) {
        this.value = value;
    }

    @Override
    public double evaluate() {
        return value;
    }

    @Override
    public String toString() {
        return Double.toString(value);
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.PRIMARY;
    }
}
