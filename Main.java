import java.util.Scanner; // Import Scanner for user input

public class Main {
    public static void main(String[] args) {
        // Initialize VariablePool and Parser
        VariablePool pool = VariablePool.getInstance();
        Parser parser = new Parser();
        Scanner scanner = new Scanner(System.in);

        // Stores the result of the last successfully evaluated expression in any mode
        Double lastEvaluatedResult = null;

        System.out.println("Welcome to Expression Evaluator!");

        while (true) {
            System.out.println("\nPlease choose a mode:");
            System.out.println("1. Evaluate Expression (e.g., 2 + 3 * x)");
            System.out.println("2. Manage Variables (e.g., x = 10, then 'vars' to view, 'result' to see last assignment/evaluation result)");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1, 2, or 3): ");

            String modeChoice = scanner.nextLine().trim(); // Read user's mode choice

            switch (modeChoice) {
                case "1": // Evaluate Expression Mode
                    System.out.println("\n--- Evaluate Expression Mode ---");
                    System.out.println("Enter an expression to evaluate, or 'back' to return to main menu.");
                    while (true) {
                        System.out.print("Expression> ");
                        String inputLine = scanner.nextLine().trim();

                        if (inputLine.equalsIgnoreCase("back")) {
                            System.out.println("Returning to main menu.");
                            break; // Exit this mode's loop and return to the main menu
                        } else if (inputLine.isEmpty()) {
                            continue; // Ignore empty lines
                        }

                        try {
                            // Disallow variable assignments in this mode for clear separation
                            if (inputLine.contains("=")) {
                                throw new RuntimeException("Variable assignment is not allowed in 'Evaluate Expression' mode. Please use 'Manage Variables' mode.");
                            }

                            Expression expression = parser.parse(inputLine);
                            lastEvaluatedResult = expression.evaluate(); // Evaluate the expression
                            System.out.println("Result: " + lastEvaluatedResult); // Immediately print the result
                        } catch (RuntimeException e) {
                            System.err.println("Error: " + e.getMessage());
                            lastEvaluatedResult = null; // Clear last result on error
                        }
                    }
                    break;

                case "2": // Manage Variables Mode
                    System.out.println("\n--- Manage Variables Mode ---");
                    System.out.println("Enter an expression (including assignments), 'vars' to view, 'result' to display last result, or 'back' to return to main menu.");
                    while (true) {
                        System.out.print("Variable> ");
                        String inputLine = scanner.nextLine().trim();

                        if (inputLine.equalsIgnoreCase("back")) {
                            System.out.println("Returning to main menu.");
                            break; // Exit this mode's loop and return to the main menu
                        } else if (inputLine.equalsIgnoreCase("vars")) {
                            System.out.println("\n--- Current Variable Values ---");
                            if (pool.getAll().isEmpty()) {
                                System.out.println("No variables defined yet.");
                            } else {
                                for (VariableExpression v : pool.getAll().values()) {
                                    System.out.println(v.getName() + " = " + v.evaluate());
                                }
                            }
                            System.out.println("-----------------------------\n");
                        } else if (inputLine.equalsIgnoreCase("result")) {
                            if (lastEvaluatedResult != null) {
                                System.out.println("Result: " + lastEvaluatedResult);
                            } else {
                                System.out.println("No expression evaluated yet to show a result.");
                            }
                        } else if (inputLine.isEmpty()) {
                            continue; // Ignore empty lines
                        } else {
                            try {
                                // Parse and evaluate the expression. For assignments, VariablePool is updated internally.
                                Expression expression = parser.parse(inputLine);
                                lastEvaluatedResult = expression.evaluate(); // Evaluate and store the result
                                // Removed the "Expression processed..." message here
                            } catch (RuntimeException e) {
                                System.err.println("Error: " + e.getMessage());
                                lastEvaluatedResult = null; // Clear last result on error
                            }
                        }
                    }
                    break;

                case "3": // Exit
                    System.out.println("Exiting Expression Evaluator. Goodbye!");
                    scanner.close(); // Close the scanner before exiting
                    return; // Terminate the program

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    break;
            }
        }
    }
}
