package com.github.onotoliy.ocalc.ir;

import java.math.BigDecimal;

/**
 * Числовой литерал в IR.
 *
 * @param value числовое значение
 */
public record LiteralExpression(BigDecimal value) implements Expression {

    @Override
    public BigDecimal evaluate(final IrVisitor visitor) {
        return visitor.evaluate(this);
    }
}
