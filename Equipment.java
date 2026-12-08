public class Equipment {
    private String equipmentID;
    private String category;
    private String name;
    private int availableQuantity;
    private int totalQuantity;
    private String status;

    public Equipment(String equipmentID, String category, String name, int totalQuantity) {
        this.equipmentID = equipmentID;
        this.category = category;
        this.name = name;
        this.totalQuantity = Math.max(0, totalQuantity);
        this.availableQuantity = this.totalQuantity;
        syncStatus();
    }

    public String getEquipmentID() { return equipmentID; }
    public String getCategory() { return category; }
    public String getName() { return name; }
    public int getAvailableQuantity() { return availableQuantity; }
    public int getTotalQuantity() { return totalQuantity; }
    public String getStatus() { return status; }

    public boolean checkAvailability(int qty) {
        return qty > 0 && qty <= availableQuantity;
    }

    public void deductQuantity(int qty) {
        if (qty <= 0) return;
        availableQuantity = Math.max(0, availableQuantity - qty);
        syncStatus();
    }

    public void restoreQuantity(int qty) {
        if (qty <= 0) return;
        availableQuantity = Math.min(totalQuantity, availableQuantity + qty);
        syncStatus();
    }

    private void syncStatus() {
        this.status = availableQuantity > 0 ? "Available" : "Unavailable";
    }
}