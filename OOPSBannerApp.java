/**
* OOPSBannerApp UC5 - String Array and Loop
 * This version stores the banner lines in a String array 
 * and uses an enhanced for-loop to print them, reducing repetitive code.
 *
 * @author Developer
 * @version 5.0
 */
public class OOPSBannerApp {
    public static void main(String[] args) {

        // Inline declaration + initialization using String.join()
        String[] banner = {
            String.join(" ", "  *****  ", "  *****  ", " ******  ", "  *****  "),
            String.join(" ", " *     * ", " *     * ", " *     * ", " *     * "),
            String.join(" ", " *     * ", " *     * ", " *     * ", " *       "),
            String.join(" ", " *     * ", " *     * ", " ******  ", "  *****  "),
            String.join(" ", " *     * ", " *     * ", " *       ", "       * "),
            String.join(" ", " *     * ", " *     * ", " *       ", " *     * "),
            String.join(" ", "  *****  ", "  *****  ", " *       ", "  *****  ")
        };

        // Enhanced for-loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}