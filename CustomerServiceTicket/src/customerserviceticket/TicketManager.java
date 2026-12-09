
package customerserviceticket;

public class TicketManager {

    private final TicketPriorityQueue activeTickets;
    private final ResolvedTicketList resolvedTickets;

    public TicketManager() {
        activeTickets = new TicketPriorityQueue();
        resolvedTickets = new ResolvedTicketList();
    }

    // Add a ticket to the correct storage.
    public boolean addTicket(Ticket ticket) {

        if (ticket == null) {
            return false;
        }

        // Prevent duplicate ticket IDs in both lists.
        if (searchTicket(ticket.getTicketId()) != null) {
            return false;
        }

        // Resolved tickets go directly to the archive.
        if (ticket.getStatus().equals("Resolved")) {
            return resolvedTickets.addTicket(ticket);
        }

        // Pending and In Progress tickets go to the priority queue.
        return activeTickets.enqueue(ticket);
    }

    // Search active tickets first, then resolved tickets.
    public Ticket searchTicket(String ticketId) {

        if (ticketId == null) {
            return null;
        }

        Ticket ticket = activeTickets.searchTicket(ticketId);

        if (ticket != null) {
            return ticket;
        }

        return resolvedTickets.searchTicket(ticketId);
    }

    // Update a ticket's status and move it when necessary.
    public boolean updateTicketStatus(String ticketId, String newStatus) {

        Ticket ticket = searchTicket(ticketId);

        if (ticket == null) {
            return false;
        }

        String oldStatus = ticket.getStatus();

        // Validate the new status before moving the ticket.
        ticket.setStatus(newStatus);

        // If the ticket is already resolved, keep it in the archive
        // unless it is being reopened.
        if (oldStatus.equals("Resolved")) {

            if (newStatus.equals("Resolved")) {
                return true;
            }

            // Reopen: add it to the active queue first.
            if (!activeTickets.enqueue(ticket)) {
                ticket.setStatus(oldStatus);
                return false;
            }

            resolvedTickets.removeTicket(ticketId);
            return true;
        }

        // If an active ticket becomes resolved, move it to the archive.
        if (newStatus.equals("Resolved")) {

            if (!resolvedTickets.addTicket(ticket)) {
                ticket.setStatus(oldStatus);
                return false;
            }

            activeTickets.removeTicket(ticketId);
            return true;
        }

        // It remains active if the status is Pending or In Progress.
        return true;
    }

    // Delete a ticket from either storage.
    public boolean deleteTicket(String ticketId) {

        if (activeTickets.removeTicket(ticketId)) {
            return true;
        }

        return resolvedTickets.removeTicket(ticketId);
    }

    // Number of active tickets.
    public int getSize() {
        return activeTickets.getSize();
    }

    // Get an active ticket by its position.
    public Ticket getTicketAt(int index) {
        return activeTickets.getTicketAt(index);
    }

    // Number of resolved tickets.
    public int getResolvedSize() {
        return resolvedTickets.getSize();
    }

    // Get a resolved ticket by its position.
    public Ticket getResolvedTicketAt(int index) {
        return resolvedTickets.getTicketAt(index);
    }

    public boolean isEmpty() {
        return activeTickets.isEmpty()
                && resolvedTickets.isEmpty();
    }
        public Ticket[] getActiveTicketsSortedByCustomerName() {

    int size = activeTickets.getSize();

    Ticket[] sortedTickets = new Ticket[size];

    // Copy active tickets into a temporary array.
    for (int i = 0; i < size; i++) {
        sortedTickets[i] = activeTickets.getTicketAt(i);
    }

    // Bubble Sort: Customer Name (A-Z).
    for (int i = 0; i < size - 1; i++) {

        for (int j = 0; j < size - i - 1; j++) {

            String name1 = sortedTickets[j].getCustomerName();
            String name2 = sortedTickets[j + 1].getCustomerName();

            if (name1.compareToIgnoreCase(name2) > 0) {

                Ticket temp = sortedTickets[j];

                sortedTickets[j] = sortedTickets[j + 1];
                sortedTickets[j + 1] = temp;
            }
        }
    }

    return sortedTickets;
}
    }

