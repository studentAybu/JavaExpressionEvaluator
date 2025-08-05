classDiagram
    direction LR
    class Expression {
        <<abstract>>
        +evaluate(): double
        +getPrecedence(): PrecedenceLevel
    }

    class UnaryExpression {
        <<abstract>>
        #arg: Expression
        +UnaryExpression(arg: Expression)
        #op(a: double): double
        #getOperatorSymbol(): String
        +toString(): String
    }

    class BinaryExpression {
        <<abstract>>
        #left: Expression
        #right: Expression
        +BinaryExpression(left: Expression, right: Expression)
        #op(a: double, b: double): double
        #getOperatorSymbol(): String
        +toString(): String
    }

    class ConstantExpression {
        -value: double
        +ConstantExpression(value: double)
        +evaluate(): double
        +toString(): String
        +getPrecedence(): PrecedenceLevel
    }

    class VariableExpression {
        -name: String
        -rhs: Expression
        +VariableExpression(name: String, rhs: Expression)
        +getName(): String
        +evaluate(): double
        +toString(): String
        +getPrecedence(): PrecedenceLevel
    }

    class AbsUnary {
        +AbsUnary(arg: Expression)
        +op(a: double): double
        +getOperatorSymbol(): String
        +toString(): String
        +getPrecedence(): PrecedenceLevel
    }

    class NegateUnary {
        +NegateUnary(arg: Expression)
        +op(a: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class AddBinary {
        +AddBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class SubtractBinary {
        +SubtractBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class MultiplyBinary {
        +MultiplyBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class DivideBinary {
        +DivideBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class ModuloBinary {
        +ModuloBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class PowerBinary {
        +PowerBinary(left: Expression, right: Expression)
        +op(a: double, b: double): double
        +getOperatorSymbol(): String
        +getPrecedence(): PrecedenceLevel
    }

    class PrecedenceLevel {
        <<enum>>
        EXPRESSION
        TERM
        POWER
        FACTOR
        PRIMARY
        -description: String
        +PrecedenceLevel(description: String)
        +getDescription(): String
    }

    class BinaryOperatorFactory {
        -operatorMap: Map<Character, BiFunction>
        -precedenceMap: Map<Character, PrecedenceLevel>
        +isOperator(c: char): boolean
        +getPrecedence(operator: char): PrecedenceLevel
        +create(operator: char, left: Expression, right: Expression): BinaryExpression
    }

    class Parser {
        -input: String
        -position: int
        +parse(input: String): Expression
        -parseExpression(minPrecedence: PrecedenceLevel): Expression
        -parsePrefix(): Expression
        -parseNumber(): Expression
        -parseVariableOrAssignment(): Expression
        -match(expected: char): boolean
        -match(expected: String): boolean
        -peek(): char
        -peek(length: int): String
    }

    class VariablePool {
        -instance: VariablePool
        -variables: Map<String, VariableExpression>
        -VariablePool()
        +getInstance(): VariablePool
        +put(v: VariableExpression): void
        +get(name: String): VariableExpression
        +getAll(): Map<String, VariableExpression>
        +getOrThrow(name: String): VariableExpression
        +clear(): void
        +toString(): String
    }

    class Main {
        +main(args: String[]): void
    }

    Expression <|-- UnaryExpression
    Expression <|-- BinaryExpression
    Expression <|-- ConstantExpression
    Expression <|-- VariableExpression

    UnaryExpression <|-- AbsUnary
    UnaryExpression <|-- NegateUnary

    BinaryExpression <|-- AddBinary
    BinaryExpression <|-- SubtractBinary
    BinaryExpression <|-- MultiplyBinary
    BinaryExpression <|-- DivideBinary
    BinaryExpression <|-- ModuloBinary
    BinaryExpression <|-- PowerBinary

    UnaryExpression "1" *-- "1" Expression : arg
    BinaryExpression "1" *-- "1" Expression : left
    BinaryExpression "1" *-- "1" Expression : right
    VariableExpression "1" *-- "1" Expression : rhs

    Parser ..> Expression : uses
    Parser ..> PrecedenceLevel : uses
    Parser ..> BinaryOperatorFactory : uses
    Parser ..> VariablePool : uses

    BinaryOperatorFactory ..> Expression : creates
    BinaryOperatorFactory ..> PrecedenceLevel : uses

    VariablePool "1" *-- "0..*" VariableExpression : manages

    Main ..> Parser : uses
    Main ..> VariablePool : uses
    Main ..> Scanner : uses

    Expression ..> PrecedenceLevel : returns
    UnaryExpression ..> PrecedenceLevel : returns
    BinaryExpression ..> PrecedenceLevel : returns
    ConstantExpression ..> PrecedenceLevel : returns
    VariableExpression ..> PrecedenceLevel : returns 