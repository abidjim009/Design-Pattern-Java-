// Step 1: Interface
interface OrderProcessor {
    void executeOrder(String orderId, String productId);
}

// Step 2: Subsystem Classes

class NotifySystem implements OrderProcessor {
    @Override
    public void executeOrder(String orderId, String productId) {
        System.out.println("Notification sent for order: " + orderId);
    }
}

class CheckInventory implements OrderProcessor {
    @Override
    public void executeOrder(String orderId, String productId) {
        System.out.println("Checking inventory for product: " + productId);
    }
}

// Step 3: Facade Class

class FacadeOrder {
    private OrderProcessor notify;
    private OrderProcessor inventory;

    public FacadeOrder() {
        this.notify = new NotifySystem();
        this.inventory = new CheckInventory();
    }

    public void placeOrder(String orderId, String productId) {
        System.out.println("Placing Order...");
        notify.executeOrder(orderId, productId);
        inventory.executeOrder(orderId, productId);
        System.out.println("Order Process Completed");
    }
}

// Step 4: Main Class

public class facadedemok {
    public static void main(String[] args) {

        FacadeOrder order = new FacadeOrder();
        order.placeOrder("ORD123", "PROD456");

    }
}
