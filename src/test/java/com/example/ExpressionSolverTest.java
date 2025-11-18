package com.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpressionSolverTest{
    private static final double E = 1e-9;

    @Test
    void setVariableTest(){
        ExpressionSolver solver_1 = new ExpressionSolver("a");
        solver_1.setVariable("a", 5);
        double result_1 = solver_1.solve();
        assertEquals(5, result_1, E);

        ExpressionSolver solver_2 = new ExpressionSolver("a+b");
        solver_2.setVariable("a", 5);
        solver_2.setVariable("b", 2);
        double result_2 = solver_2.solve();
        assertEquals(7, result_2, E);
    }

    @Test
    void SimpleArithmeticTest(){
        ExpressionSolver solver = new ExpressionSolver("2+3*4");
        double result = solver.solve();
        assertEquals(14, result, E);
    }

    @Test
    void ParenthesesTest(){
        ExpressionSolver solver = new ExpressionSolver("(2+3)*4");
        double result = solver.solve();
        assertEquals(20, result, E);
    }

    @Test
    void UnaryMinusTest(){
        ExpressionSolver solver = new ExpressionSolver("-5+3");
        double result = solver.solve();
        assertEquals(-2, result, E);
    }

    @Test
    void PowerTest(){
        ExpressionSolver solver = new ExpressionSolver("2^3^2");
        double result = solver.solve();
        assertEquals(64, result, E);
    }

    @Test
    void FactorialTest(){
        ExpressionSolver solver = new ExpressionSolver("5!");
        double result = solver.solve();
        assertEquals(120, result, E);
    }

    @Test
    void FunctionsTest(){
        ExpressionSolver solver_sin = new ExpressionSolver("sin(0)");
        assertEquals(0, solver_sin.solve(), E);

        ExpressionSolver solver_cos = new ExpressionSolver("cos(0)");
        assertEquals(1, solver_cos.solve(), E);

        ExpressionSolver solver_tg = new ExpressionSolver("tg("+Math.toRadians(45)+")");
        assertEquals(1, solver_tg.solve(), E);

        ExpressionSolver solver_ctg = new ExpressionSolver("ctg("+Math.toRadians(45)+")");
        assertEquals(1, solver_ctg.solve(), E);

        ExpressionSolver solver_exp = new ExpressionSolver("exp(1)");
        assertEquals(Math.exp(1), solver_exp.solve(), E);

        ExpressionSolver solver_log = new ExpressionSolver("log(1)");
        assertEquals(0, solver_log.solve(), E);
    }

    @Test
    void ComplexExpressionTest(){
        ExpressionSolver solver = new ExpressionSolver("(3+2)*sin(a)-4^b");
        solver.setVariable("a", Math.PI/2);
        solver.setVariable("b", 2);
        double result = solver.solve();
        assertEquals(-11, result, E);
    }

    @Test
    void NestedFunctionsTest(){
        ExpressionSolver solver = new ExpressionSolver("exp(log(5))");
        double result = solver.solve();
        assertEquals(5, result, E);
    }
}
