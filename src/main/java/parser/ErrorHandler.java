package parser;

import lombok.EqualsAndHashCode;
import parser.exceptions.ParserError;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
public class ErrorHandler {
    private final List<ParserError> errors;

    public ErrorHandler() {
        this.errors = new ArrayList<>();
    }
}
