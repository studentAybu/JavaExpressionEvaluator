public abstract class UnaryExpression extends Expression {
    protected final Expression arg;

    public UnaryExpression(Expression arg) {
        this.arg = arg;
    }

    protected abstract double op(double a);

    @Override
    public double evaluate() {
        return op(arg.evaluate());
    }
    @Override
public String toString() {
    return getOperatorSymbol() + "(" + arg.toString() + ")";
}

protected abstract String getOperatorSymbol();

public abstract PrecedenceLevel getPrecedence();
}
