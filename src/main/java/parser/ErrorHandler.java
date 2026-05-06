package parser;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.exceptions.ParserError;

import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode
public class ErrorHandler {
    private final List<ParserError> errors;

    public ErrorHandler() {
        this.errors = new ArrayList<>();
    }
}
