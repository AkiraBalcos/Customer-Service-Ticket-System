
package customerserviceticket;

public class GeneralTicket extends Ticket {

    private String concernType;

    // Existing constructor: uses Medium priority by default.
    public GeneralTicket(String ticketId, String customerName,
                         String description, String status,
                         String concernType) {

        this(ticketId, customerName, description, status,
                concernType, "Medium");
    }

    // New constructor: accepts a selected priority.
    public GeneralTicket(String ticketId, String customerName,
                         String description, String status,
                         String concernType, String priority) {

        super(ticketId, customerName, "General",
                description, status, priority);

        setConcernType(concernType);
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {

        if (concernType == null || concernType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Concern type is required.");
        }

        this.concernType = concernType.trim();
    }
}