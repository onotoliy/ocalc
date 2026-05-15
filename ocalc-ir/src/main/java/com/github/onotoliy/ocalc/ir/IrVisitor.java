package com.github.onotoliy.ocalc.ir;

import java.math.BigDecimal;

/**
 * Интерфейс посетителя для обхода IR-дерева.
 */
public interface IrVisitor {

    /**
     * Вычисление значение узла.
     *
     * @param expr Выражение.
     * @return Результат вычисления.
     */
    BigDecimal evaluate(Expression expr);

}
