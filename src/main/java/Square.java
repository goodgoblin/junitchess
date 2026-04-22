import java.util.Objects;

/** Immutable board coordinate. file=0..7 maps to a..h, rank=0..7 maps to 1..8. */
public final class Square {
    public final int file;
    public final int rank;

    public Square(int file, int rank) {
        this.file = file;
        this.rank = rank;
    }

    /** Parse algebraic notation like "e4". */
    public static Square of(String s) {
        if (s == null || s.length() != 2) {
            throw new IllegalArgumentException("bad square: " + s);
        }
        int f = Character.toLowerCase(s.charAt(0)) - 'a';
        int r = s.charAt(1) - '1';
        if (f < 0 || f > 7 || r < 0 || r > 7) {
            throw new IllegalArgumentException("bad square: " + s);
        }
        return new Square(f, r);
    }

    public boolean onBoard() {
        return file >= 0 && file < 8 && rank >= 0 && rank < 8;
    }

    @Override public String toString() {
        return "" + (char) ('a' + file) + (char) ('1' + rank);
    }

    @Override public boolean equals(Object o) {
        if (!(o instanceof Square)) return false;
        Square s = (Square) o;
        return s.file == file && s.rank == rank;
    }

    @Override public int hashCode() { return Objects.hash(file, rank); }
}
