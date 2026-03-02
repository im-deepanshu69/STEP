/**
 * OOPSBannerApp UC7 – Store Character Pattern in a Class
 * Modular and Scalable Banner Rendering using Inner Static Class
 */

public class OOPSBannerUC7 {

    /**
     * Inner Static Class to map character with its ASCII pattern
     */
    static class CharacterPatternMap {

        private final char character;
        private final String[] pattern;

        /**
         * Constructor
         * @param character character to map
         * @param pattern 7-line ASCII pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /** @return mapped character */
        public char getCharacter() {
            return character;
        }

        /** @return ASCII pattern */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Creates pattern mappings for O, P, S and space
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {

        return new CharacterPatternMap[] {

            new CharacterPatternMap('O', new String[] {
                "  ***  ",
                " *   * ",
                " *   * ",
                " *   * ",
                " *   * ",
                " *   * ",
                "  ***  "
            }),

            new CharacterPatternMap('P', new String[] {
                " ***** ",
                " *   * ",
                " *   * ",
                " ***** ",
                " *     ",
                " *     ",
                " *     "
            }),

            new CharacterPatternMap('S', new String[] {
                "  *****",
                " *     ",
                " *     ",
                "  *****",
                "      *",
                "      *",
                " ***** "
            }),

            new CharacterPatternMap(' ', new String[] {
                "        ",
                "        ",
                "        ",
                "        ",
                "        ",
                "        ",
                "        "
            })
        };
    }

    /**
     * Retrieves pattern for a given character
     */
    public static String[] getCharacterPattern(char ch,
                                               CharacterPatternMap[] charMaps) {

        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }

        // fallback to space if not found
        return getCharacterPattern(' ', charMaps);
    }

    /**
     * Prints message as banner
     */
    public static void printMessage(String message,
                                    CharacterPatternMap[] charMaps) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charMaps);
                line.append(pattern[row]).append("  ");
            }

            System.out.println(line);
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        CharacterPatternMap[] charMaps = createCharacterPatternMaps();

        String message = "OOPS";

        printMessage(message, charMaps);
    }
}