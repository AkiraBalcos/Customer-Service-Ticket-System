
package customerserviceticket;

public class TicketPriorityQueue {

    private static final int MAX_SIZE = 1000;

    private Ticket[] queue;
    private int size;

    public TicketPriorityQueue() {
        queue = new Ticket[MAX_SIZE];
        size = 0;
    }

    // Add a ticket based on its priority.
    // High comes before Medium, and Medium comes before Low.
    public boolean enqueue(Ticket ticket) {

        if (ticket == null || size >= MAX_SIZE) {
            return false;
        }

        int insertIndex = size;
        int newPriority = getPriorityValue(ticket.getPriority());

        // Shift lower-priority tickets to the right.
        // Using > instead of >= preserves FIFO order
        // for tickets with the same priority.
        while (insertIndex > 0
                && getPriorityValue(queue[insertIndex - 1].getPriority())
                > newPriority) {

            queue[insertIndex] = queue[insertIndex - 1];
            insertIndex--;
        }

        queue[insertIndex] = ticket;
        size++;

        return true;
    }

    // Remove and return the highest-priority ticket.
    public Ticket dequeue() {

        if (isEmpty()) {
            return null;
        }

        Ticket removedTicket = queue[0];

        for (int i = 1; i < size; i++) {
            queue[i - 1] = queue[i];
        }

        queue[size - 1] = null;
        size--;

        return removedTicket;
    }

    // View the highest-priority ticket without removing it.
    public Ticket peek() {

        if (isEmpty()) {
            return null;
        }

        return queue[0];
    }

    // Search for a ticket using its ID.
    public Ticket searchTicket(String ticketId) {

        if (ticketId == null) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (queue[i].getTicketId().equalsIgnoreCase(ticketId.trim())) {
                return queue[i];
            }
        }

        return null;
    }

    // Remove a ticket using its ID.
    public boolean removeTicket(String ticketId) {

        if (ticketId == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (queue[i].getTicketId().equalsIgnoreCase(ticketId.trim())) {

                for (int j = i + 1; j < size; j++) {
                    queue[j - 1] = queue[j];
                }

                queue[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    // Return a ticket at a specific position.
    public Ticket getTicketAt(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        return queue[index];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Smaller number means higher priority.
    private int getPriorityValue(String priority) {

        if (priority.equals("High")) {
            return 1;
        } else if (priority.equals("Medium")) {
            return 2;
        } else if (priority.equals("Low")) {
            return 3;
        }

        throw new IllegalArgumentException("Invalid ticket priority.");
    }
}
