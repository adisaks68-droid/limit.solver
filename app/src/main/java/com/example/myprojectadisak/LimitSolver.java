package com.example.myprojectadisak;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
public class LimitSolver {
    public double solve(String equation, double xValue) {
        Expression expression =
                new ExpressionBuilder(equation)
                        .variable("x")
                        .build()
                        .setVariable("x", xValue);
        return expression.evaluate();
    }
    public String getSteps(String equation, double xValue) {
        double result = solve(equation, xValue);
        return "ขั้นตอนการทำ:\n\n" +
                "โจทย์:\n" +
                "lim x→" + xValue +
                " (" + equation + ")\n\n" +
                "แทนค่า x = " + xValue +
                "\n\nผลลัพธ์ = " + result;
    }
}