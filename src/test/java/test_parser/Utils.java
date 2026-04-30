package test_parser;

import lexer.Lexer;
import lexer.exceptions.LexicalError;
import parser.ErrorHandler;
import parser.Parser;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.io.StringReader;

public class Utils {
    public static Parser createParser(String input) throws IOException, SourceReaderError, LexicalError {
        String FILENAME = "test.ls";
        int MAX_FRACTION_LENGTH = 6;
        int MAX_STRING_LENGTH = 1024;
        int MAX_IDENTIFIER_LENGTH = 128;

        SourceReader sr = new SourceReader(FILENAME, new StringReader(input));
        Lexer lexer = new Lexer(sr, FILENAME, MAX_IDENTIFIER_LENGTH, MAX_STRING_LENGTH, MAX_FRACTION_LENGTH);
        return new Parser(FILENAME, lexer, new ErrorHandler());
    }
}
