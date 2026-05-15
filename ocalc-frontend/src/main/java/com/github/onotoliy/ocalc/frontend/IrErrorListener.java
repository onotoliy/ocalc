package com.github.onotoliy.ocalc.frontend;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

/**
 * Класс перехватчик ошибок.
 */
public final class IrErrorListener extends BaseErrorListener {

    /**
     * Конструктор.
     */
    public IrErrorListener() {

    }

    @Override
    public void syntaxError(
            final Recognizer<?, ?> recognizer,
            final Object offendingSymbol,
            final int line,
            final int charPositionInLine,
            final String msg,
            final RecognitionException e
    ) {
        throw new IllegalArgumentException(
                String.format(
                        "Syntax error at line %s , position %s: %s",
                        line, charPositionInLine, msg
                )
        );
    }

}
