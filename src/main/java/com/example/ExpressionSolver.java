package com.example;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Класс для разбора и вычисления математических выражений,
 * содержащих числа, переменные, стандартные математические операторы
 * и функции: sin, cos, tg, ctg, exp, log, а также факториал '!'.
 *
 * Поддерживаемые операции:
 * <ul>
 *     <li>Сложение: +</li>
 *     <li>Вычитание: -</li>
 *     <li>Умножение: *</li>
 *     <li>Деление: /</li>
 *     <li>Возведение в степень: ^</li>
 *     <li>Факториал: !</li>
 *     <li>Унарный минус: u- (служебный)</li>
 * </ul>
 *
 * Скобки учитываются. Выражение автоматически преобразуется в
 * обратную польскую запись (ОПЗ/RPN) для последующего вычисления.
 *
 * Переменные задаются пользователем методом {@link #setVariable(String, double)},
 * либо запрашиваются при вычислении.
 *
 * Пример использования:
 * <pre>
 *     ExpressionSolver solver = new ExpressionSolver("(3 + 2) * sin(x)");
 *     solver.setVariable("x", 1.5);
 *     double result = solver.solve();
 * </pre>
 *
 * @author Nastya
 */
public class ExpressionSolver {

    private String expression;
    private Map<String, Double> variables = new HashMap<>();

    /** Приоритет операторов */
    private static Map<String, Integer> priority = Map.of(
        "+", 1, "-", 1, "*", 2, "/", 2, "^", 3, "!", 4, "u-", 5
    );

    /**
     * Создаёт объект решателя выражений.
     *
     * @param expr математическое выражение в виде строки
     */
    public ExpressionSolver(String expr){
        this.expression = expr.trim();
    }

    /**
     * Задаёт значение переменной для подстановки в выражение.
     *
     * @param name имя переменной (один символ)
     * @param value числовое значение
     */
    public void setVariable(String name, double value){
        variables.put(name, value);
    }

    /**
     * Выполняет вычисление выражения.
     *
     * @return результат выражения в виде double
     */
    public double solve(){
        List<String> rpn = toRPN(tokenize());
        return evalRPN(rpn);
    }

    /**
     * Разбивает выражение на токены:
     * числа, функции, переменные, операторы.
     *
     * @return список токенов
     */
    private List<String> tokenize(){
        List<String> tokens = new ArrayList<>();
        Matcher m = Pattern.compile("[0-9]+(\\.[0-9]+)?|sin|cos|tg|ctg|exp|log|[a-zA-Z]|[()+\\-*/^!]")
                .matcher(expression);
        while (m.find()) tokens.add(m.group());
        return tokens;
    }

    /**
     * Выполняет бинарную операцию над двумя числами.
     *
     * @param a левый операнд
     * @param b правый операнд
     * @param op оператор (+,-,*,/,^)
     * @return результат операции
     */
    private double calc(double a, double b, String op){
        return switch (op){
            case "+" -> a+b;
            case "-" -> a-b;
            case "*" -> a*b;
            case "/" -> {
                if (b==0) throw new RuntimeException("Деление на ноль!");
                yield a/b;
            }
            case "^" -> Math.pow(a, b);
            default -> 0;
        };
    }

    /**
     * Вычисляет факториал числа.
     *
     * @param x число (должно быть целым и ≥ 0)
     * @return n!
     */
    private double fact(double x){
        if (x<0 || x!= Math.floor(x))
            throw new RuntimeException("Факториал отрицательного или нецелого числа!");
        int n = (int) x;
        double r=1;
        for (int i = 2; i<= n; i++) r*=i;
        return r;
    }

    /**
     * Вызывает одну из поддерживаемых функций.
     *
     * @param f имя функции
     * @param x аргумент
     * @return результат функции
     */
    private double applyFunction(String f, double x){
        return switch(f){
            case "sin" -> Math.sin(x);
            case "cos" -> Math.cos(x);
            case "tg" -> Math.tan(x);
            case "ctg" -> 1/Math.tan(x);
            case "exp" -> Math.exp(x);
            case "log" -> Math.log(x);
            default -> throw new RuntimeException("Неизвестная функция: " + f);
        };
    }
    /**
     * Запрашивает у пользователя значение переменной,
     * если оно не было задано заранее.
     *
     * @param name имя переменной
     * @return введённое значение
     */
    private double AskVar(String name){
        Scanner s = new Scanner(System.in);
        System.out.print("Введите значение переменной "+ name+ ":");
        return s.nextDouble();
    }

    /**
     * Вычисляет выражение, представленное в обратной польской записи.
     *
     * @param rpn список токенов ОПЗ
     * @return результат вычисления
     */
    private double evalRPN(List<String> rpn){
        Stack<Double> st = new Stack<>();
        for (String t: rpn){
            if (t.matches("[0-9.]+")) st.push(Double.parseDouble(t));
            else if (t.matches("[a-zA-Z]")){
                if (!variables.containsKey(t)) variables.put(t, AskVar(t));
                st.push(variables.get(t));
            }else if (t.equals("u-")) st.push(-st.pop());
            else if (t.matches("[+\\-*/^]")){
                double b = st.pop(), a = st.pop();
                st.push(calc(a, b, t));
            }
            else if (t.equals("!")){
                st.push(fact(st.pop()));
            }
            else{
                double x = st.pop();
                st.push(applyFunction(t, x));
            }
        }
        return st.pop();
    }

    /**
     * Преобразует инфиксное выражение в обратную польскую запись
     * алгоритмом сортировочной станции (Shunting Yard).
     *
     * @param tokens список токенов выражения
     * @return список токенов в формате ОПЗ
     */
    private List<String> toRPN(List<String> tokens) {
        // — Код без изменений —
        List<String> output = new ArrayList<>();
    Stack<String> stack = new Stack<>();
    boolean expectingUnary = true;

    for (String token : tokens) {
        if (token.matches("[0-9.]+|[a-zA-Z]")) {
            output.add(token);
            expectingUnary = false;
        }
        else if (token.matches("sin|cos|tg|ctg|exp|log")) {
            stack.push(token);
            expectingUnary = true;
        }
        else if (token.equals("(")) {
            stack.push(token);
            expectingUnary = true;
        }
        else if (token.equals(")")) {
            // Выгружаем операторов до открывающей скобки
            while (!stack.isEmpty() && !stack.peek().equals("(")) {
                output.add(stack.pop());
            }
            if (stack.isEmpty()) {
                throw new RuntimeException("Ошибка: лишняя закрывающая скобка ')'");
            }
            stack.pop(); // убираем "("

            // Если затем функция — добавляем
            if (!stack.isEmpty() && stack.peek().matches("sin|cos|tg|ctg|exp|log")) {
                output.add(stack.pop());
            }

            expectingUnary = false;
        }
        else if (token.matches("[+\\-*/^!]")) {
            // Унарный минус
            if (token.equals("-") && expectingUnary) {
                token = "u-";
            }

            while (!stack.isEmpty()
                    && !stack.peek().equals("(")
                    && priority.getOrDefault(stack.peek(), -1) >= priority.getOrDefault(token, -1)) {
                output.add(stack.pop());
            }

            stack.push(token);
            expectingUnary = true;
        }
        else {
            throw new RuntimeException("Неизвестный токен: " + token);
        }
    }

    // Выгружаем остаток стека
    while (!stack.isEmpty()) {
        if (stack.peek().equals("(")) {
            throw new RuntimeException("Ошибка: отсутствует закрывающая скобка ')'");
        }
        output.add(stack.pop());
    }

    return output;
    }
}