package com.github.onotoliy.ocalc.ir;

import java.math.BigDecimal;

public record SubtractExpression(
        Expression left,
        Expression right
) implements BinaryExpression {
    @Override
    public BigDecimal evaluate(final IrVisitor visitor) {
        return visitor.evaluate(this);
    }
}
