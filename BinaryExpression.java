public abstract class BinaryExpression extends Expression {
    protected final Expression left;
    protected final Expression right;

    public BinaryExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    protected abstract double op(double a, double b);

    @Override
    public double evaluate() {
        return op(left.evaluate(), right.evaluate());
    }

    @Override
    public String toString() {
        return "(" + left.toString() + " " + getOperatorSymbol() + " " + right.toString() + ")";
    }

    protected abstract String getOperatorSymbol();

       public abstract PrecedenceLevel getPrecedence();
}
