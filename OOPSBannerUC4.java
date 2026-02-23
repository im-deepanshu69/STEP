public class OOPSBannerUC4 {
    public static void main(String[] args) {

        String[] pattern = {
            " *****     *****     ******     ***** ",
            "*     *   *     *    *     *   *     *",
            "*     *   *     *    *     *   *      ",
            "*     *   *     *    ******     ***** ",
            "*     *   *     *    *              * ",
            "*     *   *     *    *        *     * ",
            " *****     *****     *         *****  "
        };

        for (int i = 0; i < pattern.length; i++) {
            System.out.println(pattern[i]);
        }
    }
}