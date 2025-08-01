public enum PrecedenceLevel {
    EXPRESSION("addition/subtraction"),  // +, -
    TERM("multiplication/division"),        // *, /
    POWER("exponentiation"),              // ^ (New)
    FACTOR("unary/parentheses"),      // unary, parantez
    PRIMARY("constants/variables");      // sabit, değişken

    private final String description;

    PrecedenceLevel(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
