

public class Parser {
    private String input;
    private int position;

    public Expression parse(String input) {
        this.input = input.replaceAll("\\s+", ""); // Remove all whitespace
        this.position = 0;
        return parseExpression(PrecedenceLevel.EXPRESSION); // Start parsing with the lowest precedence
    }

    // Main method for the Pratt Parser
    private Expression parseExpression(PrecedenceLevel minPrecedence) {
        Expression left = parsePrefix(); // First, parse the prefix (unary or primary) expression

        // Handle infix binary operators
        while (position < input.length()) {
            // REMOVE THE SPECIAL HANDLING FOR "^2" HERE
            /*
            if (peek(2).equals("^2")) { // Peek for "^2"
                if (PrecedenceLevel.FACTOR.ordinal() < minPrecedence.ordinal()) {
                    break;
                }
                position += 2; // Consume "^2"
                left = new SquareUnary(left); // Apply SquareUnary to the left expression
                continue; // Continue checking for more postfix or binary operators
            }
            */

            // Check for binary operators (including the new '^' operator)
            if (BinaryOperatorFactory.isOperator(peek())) {
                char operator = peek();
                PrecedenceLevel operatorPrecedence = BinaryOperatorFactory.getPrecedence(operator);

                // If the current operator's precedence is strictly lower than the minimum precedence, break the loop.
                // This ensures that lower precedence operators are processed later and handles left-associativity correctly.
                if (operatorPrecedence.ordinal() < minPrecedence.ordinal()) {
                    break;
                }

                position++; // Consume the operator
                // Recursively parse the right-hand side with the current operator's precedence
                // This ensures correct associativity and precedence handling for infix operators
                // NOTE: For right-associative operators like power, we'd typically pass operatorPrecedence,
                // but for left-associative, we pass operatorPrecedence + 1 or similar for next level.
                // Power is typically right-associative, so it should be operatorPrecedence.
                // For this simple parser, the current `operatorPrecedence` will generally work,
                // but for true right-associativity for ^, parseExpression(operatorPrecedence) is correct.
                Expression right = parseExpression(operatorPrecedence);
                left = BinaryOperatorFactory.create(operator, left, right); // Create a new binary expression
            } else {
                break; // No more operators to apply at this precedence level
            }
        }

        return left;
    }

    // Parses prefix (unary or primary) expressions
    private Expression parsePrefix() {
        char current = peek();

        // Unary Negation
        if (current == '-') {
            position++;
            return new NegateUnary(parsePrefix()); // A prefix expression can follow a Negate operator
        }
        // Unary Abs (e.g., |5|)
        if (match("|")) {
            Expression expr = parseExpression(PrecedenceLevel.EXPRESSION); // Parse the expression inside parentheses with lowest precedence
            if (!match('|')) {
                throw new RuntimeException("Expected closing '|' after absolute value.");
            }
            return new AbsUnary(expr);
        }
        // REMOVE THE UNARY SQUARE CHECK FROM HERE
        /*
        // Unary Square (e.g., x^2) - This is now handled by binary '^'
        if (match("^2")) {
            Expression expr = parsePrefix(); // A prefix expression can follow a Square operator
            return new SquareUnary(expr);
        }
        */

        // Parenthesized expression
        if (current == '(') {
            position++; // Consume '('
            Expression expr = parseExpression(PrecedenceLevel.EXPRESSION); // Parse content with lowest precedence
            if (peek() != ')') {
                throw new RuntimeException("Expected closing ')'");
            }
            position++; // Consume ')'
            return expr;
        }

        // Number or Variable (Primary expressions)
        if (Character.isDigit(current)) {
            return parseNumber();
        }
        if (Character.isLetter(current)) {
            return parseVariableOrAssignment(); // Could be a variable reference or an assignment
        }

        throw new RuntimeException("Unexpected character: " + current);
    }

    private Expression parseNumber() {
        int start = position;
        // Handle negative numbers (only if it's the start of a number)
        if (peek() == '-' && (position == 0 || (position > 0 && !Character.isDigit(input.charAt(position - 1)) && input.charAt(position - 1) != '.' && !Character.isLetterOrDigit(input.charAt(position - 1)) && input.charAt(position - 1) != ')'))) {
            position++;
        }
        while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
            position++;
        }
        String numStr = input.substring(start, position);
        try {
            return new ConstantExpression(Double.parseDouble(numStr));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid number format: " + numStr);
        }
    }

    private Expression parseVariableOrAssignment() {
        int start = position;
        while (position < input.length() && Character.isLetterOrDigit(input.charAt(position))) {
            position++;
        }
        String name = input.substring(start, position);

        // Check for assignment operator
        if (match('=')) {
            Expression rhs = parseExpression(PrecedenceLevel.EXPRESSION); // Parse the right-hand side with lowest precedence
            return new VariableExpression(name, rhs);
        } else {
            // It's just a variable reference
            VariableExpression var = VariablePool.getInstance().get(name);
            if (var == null) {
                throw new RuntimeException("Undefined variable: " + name);
            }
            return var;
        }
    }


    // Helper methods for matching characters/strings and peeking
    private boolean match(char expected) {
        if (position < input.length() && input.charAt(position) == expected) {
            position++;
            return true;
        }
        return false;
    }

    private boolean match(String expected) {
        if (position + expected.length() <= input.length() && input.substring(position, position + expected.length()).equals(expected)) {
            position += expected.length();
            return true;
        }
        return false;
    }

    private char peek() {
        if (position < input.length()) {
            return input.charAt(position);
        }
        return '\0'; // End of input marker
    }

    private String peek(int length) {
        if (position + length <= input.length()) {
            return input.substring(position, position + length);
        }
        return ""; // Return empty string if not enough characters
    }
}
