package test_source_reader;

import org.junit.jupiter.api.Test;
import source_reader.LineEndingStyle;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.NewLineTypeMismatchError;
import source_reader.exceptions.SingleCarriageReturnError;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

class TestSourceReader {
    @Test
    void nextCharDefaultChar() throws IOException, SourceReaderError {
        String input = "test";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('t', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
        assertEquals(LineEndingStyle.UNKNOWN, sr.getLineEndingStyle());
    }

    @Test
    void nextCharSpecialPosixNewLine() throws IOException, SourceReaderError {
        String input = "\ntest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\n', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(2, srLine);
        assertEquals(1, srColumn);
        assertEquals(LineEndingStyle.POSIX, sr.getLineEndingStyle());
    }

    @Test
    void nextCharSpecialWindowsCarriage() throws IOException, SourceReaderError {
        String input = "\r\ntest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\n', new Position(1, 1));

        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(2, srLine);
        assertEquals(1, srColumn);
        assertEquals(LineEndingStyle.WINDOWS, sr.getLineEndingStyle());
    }

    @Test
    void nextCharSpecialWindowsCarriageNextChar() throws IOException, SourceReaderError {
        String input = "\r\ntest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        sr.nextChar();
        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('t', new Position(2, 1));

        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(2, srLine);
        assertEquals(2, srColumn);
        assertEquals(LineEndingStyle.WINDOWS, sr.getLineEndingStyle());
    }

    @Test
    void nextCharSpecialTab() throws IOException, SourceReaderError {
        String input = "\ttest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\t', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(5,  srColumn);
    }

    @Test
    void nextCharSpecialSingleQuote() throws IOException, SourceReaderError {
        String input = "'test";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\'', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialDoubleQuotes() throws IOException, SourceReaderError {
        String input = "\"test";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('"', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialBackslash() throws IOException, SourceReaderError {
        String input = "\\test";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\\', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialEndOfFile() throws IOException, SourceReaderError {
        String input = "";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar(-1, new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(1, srColumn);
    }

    @Test
    void nextCharInvalidSingleCarriageReturn() throws IOException, SourceReaderError {
        String input = "\rtest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        SingleCarriageReturnError error = assertThrows(SingleCarriageReturnError.class, sr::nextChar);
        String expectedMessage = error.getMessage();
        String correctMessage = "[SingleCarriageReturnError] file: test.ls line: 1 column: 1 "
                + "communicate: Invalid file structure. Found abandoned '\\r' char";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextCharInvalidPosixWindowsNewLineMismatch() throws IOException, SourceReaderError {
        String input = "\nt\r\ntest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        sr.nextChar();
        sr.nextChar();

        NewLineTypeMismatchError error = assertThrows(NewLineTypeMismatchError.class, sr::nextChar);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NewLineTypeMismatchError] file: test.ls line: 2 column: 2 "
                + "communicate: Invalid file structure. Found windows new line symbol after posix's one";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextCharInvalidWindowsPosixNewLineMismatch() throws IOException, SourceReaderError {
        String input = "\r\nt\ntest";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));

        sr.nextChar();
        sr.nextChar();

        NewLineTypeMismatchError error = assertThrows(NewLineTypeMismatchError.class, sr::nextChar);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NewLineTypeMismatchError] file: test.ls line: 2 column: 2 "
                + "communicate: Invalid file structure. Found posix new line symbol after windows's one";

        assertEquals(correctMessage, expectedMessage);
    }
}
