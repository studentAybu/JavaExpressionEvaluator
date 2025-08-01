public class AbsUnary extends UnaryExpression {
    public AbsUnary(Expression arg) {
        super(arg);
    }

    @Override
    protected double op(double a) {
        return Math.abs(a);
    }

    @Override
    protected String getOperatorSymbol() {
        return "||";
      }

    @Override
    public String toString() {
        return "|" + arg.toString() + "|";
    }

    @Override
    public PrecedenceLevel getPrecedence() {
        return PrecedenceLevel.FACTOR;
    }
}
