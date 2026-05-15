package com.github.onotoliy.ocalc.ir;

import java.math.BigDecimal;

/**
 * Выражение.
 */
public interface Expression {

    /**
     * Вычисляет выражение.
     *
     * @param visitor
     * @return Результат вычисления.
     */
    BigDecimal evaluate(IrVisitor visitor);
}
