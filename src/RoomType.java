public class RoomType {
    public enum RoomKind { SINGLE, DOUBLE, SUITE }

    private RoomKind kind;
    private double pricePerNight;

    public RoomType(RoomKind kind, double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.kind = kind;
        this.pricePerNight = pricePerNight;
    }

    public RoomKind getKind() {
        return kind;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof RoomType)) return false;
        RoomType other = (RoomType) obj;
        return this.kind == other.kind && 
               Double.compare(this.pricePerNight, other.pricePerNight) == 0;
    }

    @Override
    public String toString() {
        return kind + " Room - $" + pricePerNight + "/night";
    }
}