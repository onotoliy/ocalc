package com.github.onotoliy.ocalc.backend;

import com.github.onotoliy.ocalc.ir.AddExpression;
import com.github.onotoliy.ocalc.ir.DivideExpression;
import com.github.onotoliy.ocalc.ir.Expression;
import com.github.onotoliy.ocalc.ir.IrVisitor;
import com.github.onotoliy.ocalc.ir.LiteralExpression;
import com.github.onotoliy.ocalc.ir.MultiplyExpression;
import com.github.onotoliy.ocalc.ir.SubtractExpression;

import java.math.BigDecimal;

/**
 * Класс описывающий вычисление выражения.
 */
public final class Evaluator implements IrVisitor {

    /**
     * Конструктор.
     */
    public Evaluator() {

    }

    @Override
    public BigDecimal evaluate(final Expression expr) {
        return switch (expr) {
            case LiteralExpression e -> e.value();
            case AddExpression e ->
                    e.left().evaluate(this).add(e.right().evaluate(this));
            case SubtractExpression e ->
                    e.left().evaluate(this).subtract(e.right().evaluate(this));
            case MultiplyExpression e ->
                    e.left().evaluate(this).multiply(e.right().evaluate(this));
            case DivideExpression e ->
                    e.left().evaluate(this).divide(e.right().evaluate(this));
            default -> throw new UnsupportedOperationException(
                    expr.getClass().getSimpleName()
            );
        };
    }

}
