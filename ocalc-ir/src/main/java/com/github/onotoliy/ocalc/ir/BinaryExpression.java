package com.github.onotoliy.ocalc.ir;

/**
 * Бинарная операция.
 */
public interface BinaryExpression extends Expression {

    /**
     * Возвращает левую часть выражения.
     *
     * @return Левая часть выражения.
     */
    Expression left();

    /**
     * Возвращает правую часть выражения.
     *
     * @return Правая часть выражения.
     */
    Expression right();
}
