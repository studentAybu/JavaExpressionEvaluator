public class DivideBinary extends BinaryExpression {
    public DivideBinary(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    protected double op(double a, double b) {
        if (b == 0)
            throw new ArithmeticException("Division by zero");
        return a / b;
    }

    @Override
    protected String getOperatorSymbol() {
        return "/";
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.TERM;
    }
}
