package com.github.onotoliy.ocalc.frontend;

import com.github.onotoliy.ocalc.antlr.ExpressionLexer;
import com.github.onotoliy.ocalc.antlr.ExpressionParser;
import com.github.onotoliy.ocalc.ir.Expression;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

/**
 * Класс описывающий парсинг входной строки в IR.
 */
public final class IrParser {

    /**
     * Конструктор.
     */
    public IrParser() {

    }

    /**
     * Парсинг входной строки в IR.
     *
     * @param expression Входная строка
     * @return IR.
     */
    public Expression parse(final String expression) {
        ExpressionLexer lexer = new ExpressionLexer(
                CharStreams.fromString(expression)
        );
        lexer.removeErrorListeners();
        lexer.addErrorListener(new IrErrorListener());

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        ExpressionParser parser = new ExpressionParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new IrErrorListener());

        return new IrBuilder().visit(parser.expr());
    }

}
