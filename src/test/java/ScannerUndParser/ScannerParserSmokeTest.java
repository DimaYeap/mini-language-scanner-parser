package ScannerUndParser;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ScannerParserSmokeTest {
    public static void main(String[] args) throws Exception {
        testArithmeticTokens();
        testKeywordIdentifierAndFloat();
        testParserAcceptsBalancedExpression();
        System.out.println("All scanner/parser smoke tests passed.");
    }

    private static void testArithmeticTokens() throws Exception {
        List<Byte> actual = scan("12 + 3 * ( 4 - 1 )");
        assertTypes(
                "arithmetic expression",
                actual,
                TokenList.NUM, TokenList.PLUS, TokenList.NUM, TokenList.MULT,
                TokenList.OPEN_PAR, TokenList.NUM, TokenList.MINUS,
                TokenList.NUM, TokenList.CLOSE_PAR);
    }

    private static void testKeywordIdentifierAndFloat() throws Exception {
        List<Byte> actual = scan("float value = 12.5 ;");
        assertTypes(
                "declaration-like input",
                actual,
                TokenList.Keyword, TokenList.ID, TokenList.EQUAL,
                TokenList.FLOAT, TokenList.SEMICOLON);
    }

    private static void testParserAcceptsBalancedExpression() throws Exception {
        Path input = writeInput("2 + 3 * ( 4 - 1 )");
        scan(input);
        ParserM.resetParserState();
        ParserM parser = new ParserM(0, input.toString());
        if (!parser.EXPRESSION(0)) {
            throw new AssertionError("parser rejected a balanced arithmetic expression");
        }
    }

    private static List<Byte> scan(String source) throws Exception {
        return scan(writeInput(source));
    }

    private static List<Byte> scan(Path input) {
        LA.resetTokens();
        LA scanner = new LA(input.toString());
        while (!"$".equals(scanner.Nexttoken())) {
            // Token lists are populated by the scanner.
        }
        return new ArrayList<>(LA.TokenType);
    }

    private static Path writeInput(String source) throws Exception {
        Path input = Files.createTempFile("scanner-parser-", ".txt");
        Files.writeString(input, source);
        input.toFile().deleteOnExit();
        return input;
    }

    private static void assertTypes(String label, List<Byte> actual, Byte... expected) {
        List<Byte> expectedList = Arrays.asList(expected);
        if (!expectedList.equals(actual)) {
            throw new AssertionError(label + ": expected " + expectedList + ", got " + actual);
        }
    }
}

