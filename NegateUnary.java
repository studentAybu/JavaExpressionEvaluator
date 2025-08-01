public class NegateUnary extends UnaryExpression {
    public NegateUnary(Expression arg) {
        super(arg);
    }

    @Override
    protected double op(double a) {
        return -a;
    }

    @Override
    protected String getOperatorSymbol() {
        return "-";
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.FACTOR;
    }
}
