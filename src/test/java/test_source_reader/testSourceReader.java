package test_source_reader;

import org.junit.jupiter.api.Test;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestSourceReader {
    @Test
    void nextCharDefaultChar() throws IOException {
        String input = "test";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('t', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialPosixNewLine() throws IOException {
        String input = "\ntest";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\n', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialWindowsCarriage() throws IOException {
        String input = "\rtest";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('t', new Position(1, 1));

        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialTab() throws IOException {
        String input = "\ttest";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\t', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(5,  srColumn);
    }

    @Test
    void nextCharSpecialSingleQuote() throws IOException {
        String input = "'test";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\'', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialDoubleQuotes() throws IOException {
        String input = "\"test";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('"', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialBackslash() throws IOException {
        String input = "\\test";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar('\\', new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(2, srColumn);
    }

    @Test
    void nextCharSpecialEndOfFile() throws IOException {
        String input = "";
        SourceReader sr = new SourceReader(new StringReader(input));

        SourceChar result = sr.nextChar();
        SourceChar correct = new SourceChar(-1, new Position(1, 1));
        int srLine = sr.getLine();
        int srColumn = sr.getColumn();

        assertEquals(correct, result);
        assertEquals(1, srLine);
        assertEquals(1, srColumn);
    }
}
