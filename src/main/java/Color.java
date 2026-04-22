/** Which side a piece belongs to. Kept as an enum so we can't accidentally
 *  pass an invalid value, and so switches are exhaustive. */
public enum Color {
    WHITE, BLACK;

    public Color opposite() {
        return this == WHITE ? BLACK : WHITE;
    }
}
