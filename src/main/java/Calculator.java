interface Expression {
    int interpret();
}

class NumberExpression implements Expression {
    private final int number;
    public NumberExpression(int number) {
        this.number = number;
    }
    @Override
    public int interpret() {
        System.out.println("Interpreting number: " + number);
        return number;
    }
}

class ExpressionParser {
    public static Expression parse(String expression) {
        String[] tokens = expression.split(" ");
        java.util.Stack<Expression> stack = new java.util.Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            switch (token) {
                case "+":
                    Expression leftAdd = stack.pop();
                    Expression rightAdd = new NumberExpression(Integer.parseInt(tokens[++i]));
                    stack.push(new Add(leftAdd, rightAdd));
                    break;
                case "-":
                    Expression leftSub = stack.pop();
                    Expression rightSub = new NumberExpression(Integer.parseInt(tokens[++i]));
                    stack.push(new Subtract(leftSub, rightSub));
                    break;
                default:
                    stack.push(new NumberExpression(Integer.parseInt(token)));
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException(" expression: leftover stack = " + stack);
        }
        return stack.pop();
    }
}

class Add implements Expression {
    private final Expression left, right;
    public Add(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }
    @Override
    public int interpret() {
        int a = left.interpret();
        int b = right.interpret();
        int result = a + b;
        System.out.println("Adding: " + a + " + " + b + " = " + result);
        return result;
    }
}

class Subtract implements Expression {
    private final Expression left, right;
    public Subtract(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }
    @Override
    public int interpret() {
        int a = left.interpret();
        int b = right.interpret();
        int result = a - b;
        System.out.println("Subtracting: " + a + " - " + b + " = " + result);
        return result;
    }
}

public class Calculator {
    public static void main(String[] args) {
        String expression = "10 - 5 + 8 + 2";
        try {
            Expression parsedExpression = ExpressionParser.parse(expression);
            int result = parsedExpression.interpret();
            System.out.println("Result: " + result);
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid number format in expression");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}