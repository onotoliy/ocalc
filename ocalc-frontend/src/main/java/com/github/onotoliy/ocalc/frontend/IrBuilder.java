package com.github.onotoliy.ocalc.frontend;

import com.github.onotoliy.ocalc.antlr.ExpressionBaseVisitor;
import com.github.onotoliy.ocalc.antlr.ExpressionParser;
import com.github.onotoliy.ocalc.ir.AddExpression;
import com.github.onotoliy.ocalc.ir.DivideExpression;
import com.github.onotoliy.ocalc.ir.Expression;
import com.github.onotoliy.ocalc.ir.LiteralExpression;
import com.github.onotoliy.ocalc.ir.MultiplyExpression;
import com.github.onotoliy.ocalc.ir.SubtractExpression;

import java.math.BigDecimal;

/**
 * Класс строящий IR из дерева разбора ANTLR.
 */
public final class IrBuilder extends ExpressionBaseVisitor<Expression> {

    /**
     * Конструктор.
     */
    public IrBuilder() {

    }

    @Override
    public Expression visitExpr(final ExpressionParser.ExprContext ctx) {
        if (ctx.getChildCount() == 3) {
            Expression left = visit(ctx.getChild(0));
            String op = ctx.getChild(1).getText();
            Expression right = visit(ctx.getChild(2));

            return toExpression(left, op, right);
        }
        return visit(ctx.getChild(0));
    }

    @Override
    public Expression visitTerm(final ExpressionParser.TermContext ctx) {
        if (ctx.getChildCount() == 3) {
            Expression left = visit(ctx.getChild(0));
            String op = ctx.getChild(1).getText();
            Expression right = visit(ctx.getChild(2));

            return toExpression(left, op, right);
        }
        return visit(ctx.getChild(0));
    }

    @Override
    public Expression visitFactor(final ExpressionParser.FactorContext ctx) {
        if (ctx.NUMBER() != null) {
            final String number = ctx.NUMBER().getText();
            return new LiteralExpression(new BigDecimal(number));
        } else {
            return visit(ctx.expr());
        }
    }

    private Expression toExpression(
            final Expression left,
            final String op, final
            Expression right
    ) {
        return switch (op) {
            case "+" -> new AddExpression(left, right);
            case "-" -> new SubtractExpression(left, right);
            case "*" -> new MultiplyExpression(left, right);
            case "/" -> new DivideExpression(left, right);
            default -> throw new UnsupportedOperationException();
        };
    }
}

