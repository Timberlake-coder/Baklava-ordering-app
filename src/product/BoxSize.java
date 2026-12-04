package product;

public enum BoxSize {
    SMALL(6, 1.0),
    MEDIUM(12, 1.8),
    LARGE(24, 3.4);

    private final int pieces;
    private final double priceFactor;

    BoxSize(int pieces, double priceFactor) {
        this.pieces = pieces;
        this.priceFactor = priceFactor;
    }

    public int getPieces() {
        return pieces;
    }

    public double getPriceFactor() {
        return priceFactor;
    }
}
