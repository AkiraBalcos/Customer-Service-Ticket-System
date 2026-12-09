
package customerserviceticket;

public class ResolvedTicketList {

    private static final int MAX_SIZE = 1000;

    private Ticket[] resolvedTickets;
    private int size;

    public ResolvedTicketList() {
        resolvedTickets = new Ticket[MAX_SIZE];
        size = 0;
    }

    // Add a resolved ticket to the archive.
    public boolean addTicket(Ticket ticket) {

        if (ticket == null || size >= MAX_SIZE) {
            return false;
        }

        resolvedTickets[size] = ticket;
        size++;

        return true;
    }

    // Search for a resolved ticket using its ID.
    public Ticket searchTicket(String ticketId) {

        if (ticketId == null) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (resolvedTickets[i].getTicketId()
                    .equalsIgnoreCase(ticketId.trim())) {

                return resolvedTickets[i];
            }
        }

        return null;
    }

    // Remove a resolved ticket using its ID.
    public boolean removeTicket(String ticketId) {

        if (ticketId == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (resolvedTickets[i].getTicketId()
                    .equalsIgnoreCase(ticketId.trim())) {

                for (int j = i + 1; j < size; j++) {
                    resolvedTickets[j - 1] = resolvedTickets[j];
                }

                resolvedTickets[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    // Get a resolved ticket at a specific position.
    public Ticket getTicketAt(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        return resolvedTickets[index];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
