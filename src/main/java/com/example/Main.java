package com.example;

public class Main{

    public static void main(String[] args) {
        System.out.println("Hello World!");
        ExpressionSolver solver_1 = new ExpressionSolver("(3 + 2) * sin(a) - 4^b");
        solver_1.setVariable("a", 5);
        solver_1.setVariable("b", 2);
        System.out.println("Результат: "+ solver_1.solve());

        ExpressionSolver solver_2 = new ExpressionSolver("cos(x) * (y - 3!) + 2^z");
        solver_2.setVariable("x", 5);
        solver_2.setVariable("y", 2);
        solver_2.setVariable("z", 4);
        System.out.println("Результат: "+ solver_2.solve());

        ExpressionSolver solver_3 = new ExpressionSolver("exp(-t) + log(r^2 + 1)");
        solver_3.setVariable("t", 5);
        solver_3.setVariable("r", 2);
        System.out.println("Результат: "+ solver_3.solve());
    }
}