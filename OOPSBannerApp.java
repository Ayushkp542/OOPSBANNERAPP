public class OOPSBannerApp {
 /**
 * Inner Static Class to encapsulate character and its pattern
 */
static class CharacterPattern {

    private char character;
    private String[] pattern;

    /**
     * Constructor to initialize character and pattern
     * @param character letter
     * @param pattern 7-line banner pattern
     */
    public CharacterPattern(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    /**
     * Getter for character
     */
    public char getCharacter() {
        return character;
    }

    /**
     * Getter for pattern
     */
    public String[] getPattern() {
        return pattern;
    }
}

/**
 * Utility method to create O pattern
 */
public static String[] getOPattern() {
    return new String[]{
            " ***** ",
            " *   * ",
            " *   * ",
            " *   * ",
            " *   * ",
            " *   * ",
            " ***** "
    };
}

/**
 * Utility method to create P pattern
 */
public static String[] getPPattern() {
    return new String[]{
            " ***** ",
            " *   * ",
            " *   * ",
            " ***** ",
            " *     ",
            " *     ",
            " *     "
    };
}

/**
 * Utility method to create S pattern
 */
public static String[] getSPattern() {
    return new String[]{
            " ***** ",
            " *     ",
            " *     ",
            " ***** ",
            "     * ",
            "     * ",
            " ***** "
    };
}

public static void main(String[] args) {

    // Create objects
    CharacterPattern O = new CharacterPattern('O', getOPattern());
    CharacterPattern P = new CharacterPattern('P', getPPattern());
    CharacterPattern S = new CharacterPattern('S', getSPattern());

    CharacterPattern[] word = {O, O, P, S};

    // Print banner
    for (int i = 0; i < 7; i++) {
        StringBuilder line = new StringBuilder();
        for (CharacterPattern cp : word) {
            line.append(cp.getPattern()[i]).append("  ");
        }
        System.out.println(line);
    }
}
}





