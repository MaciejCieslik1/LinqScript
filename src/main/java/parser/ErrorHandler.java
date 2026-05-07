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

    public void addError(ParserError error) {
        this.errors.add(error);
    }
}
