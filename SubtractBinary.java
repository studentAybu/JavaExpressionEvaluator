public class SubtractBinary extends BinaryExpression {
    public SubtractBinary(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected double op(double a, double b) {
        return a - b;
    }

    @Override
    protected String getOperatorSymbol() {
        return "-";
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.EXPRESSION;
    }
}
