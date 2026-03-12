@Service
public class InventoryConsumer {

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consume(String message) {

        System.out.println("Inventory Service received order: " + message);

        System.out.println("Stock Updated");
    }
}