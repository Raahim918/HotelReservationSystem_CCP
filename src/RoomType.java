public class RoomType {
    public enum RoomKind {
        SINGLE, DOUBLE, SUITE
    }

    private RoomKind kind;
    private double cost;

    public RoomType(RoomKind kind, double cost) {
        if (cost <= 0) {
            throw new IllegalArgumentException("Cost must be positive");
        }
        this.kind = kind;
        this.cost = cost;
    }

    public RoomKind getKind() {
        return kind;
    }

    public double getCost() {
        return cost;
    }
}