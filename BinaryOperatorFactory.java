import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class BinaryOperatorFactory {
    private static final Map<Character, BiFunction<Expression, Expression, BinaryExpression>> operatorMap = new HashMap<>();
    private static final Map<Character, PrecedenceLevel> precedenceMap = new HashMap<>(); // New map for precedence levels

    static {
        operatorMap.put('+', AddBinary::new);
        operatorMap.put('-', SubtractBinary::new);
        operatorMap.put('*', MultiplyBinary::new);
        operatorMap.put('/', DivideBinary::new);
        operatorMap.put('%', ModuloBinary::new); // New: Add ModuloBinary
        operatorMap.put('^', PowerBinary::new); // New: Add PowerBinary

        precedenceMap.put('+', PrecedenceLevel.EXPRESSION);
        precedenceMap.put('-', PrecedenceLevel.EXPRESSION);
        precedenceMap.put('*', PrecedenceLevel.TERM);
        precedenceMap.put('/', PrecedenceLevel.TERM);
        precedenceMap.put('%', PrecedenceLevel.TERM); // New: Add precedence for Modulo
        precedenceMap.put('^', PrecedenceLevel.POWER); // New: Add precedence for Power
    }

    public static boolean isOperator(char c) {
        return operatorMap.containsKey(c);
    }


    public static PrecedenceLevel getPrecedence(char operator) {
        return precedenceMap.get(operator);
    }

    public static BinaryExpression create(char operator, Expression left, Expression right) {
        BiFunction<Expression, Expression, BinaryExpression> constructor = operatorMap.get(operator);
        if (constructor == null) {
            throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
        return constructor.apply(left, right);
    }
}
