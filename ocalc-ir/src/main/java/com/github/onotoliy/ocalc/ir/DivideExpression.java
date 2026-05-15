package com.github.onotoliy.ocalc.ir;

import java.math.BigDecimal;

/**
 * Операция деления.
 *
 * @param left Левая часть выражения.
 * @param right Правая часть выражения.
 */
public record DivideExpression(
        Expression left,
        Expression right
) implements BinaryExpression {
    @Override
    public BigDecimal evaluate(final IrVisitor visitor) {
        return visitor.evaluate(this);
    }
}
