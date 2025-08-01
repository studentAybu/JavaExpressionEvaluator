public class PowerBinary extends BinaryExpression {
    public PowerBinary(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected double op(double a, double b) {
        return Math.pow(a, b);
    }

    @Override
    protected String getOperatorSymbol() {
        return "^";
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.POWER; // New precedence level for power
    }
}
