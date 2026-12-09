
package customerserviceticket;

import java.io.*;

public class TicketFileStorage {

    private static final String FILE_NAME = "tickets.dat";

    // SAVE ACTIVE AND RESOLVED TICKETS
    public static void saveTickets(TicketManager manager)
            throws IOException {

        try (DataOutputStream output = new DataOutputStream(
                new BufferedOutputStream(
                        new FileOutputStream(FILE_NAME)))) {

            int totalTickets = manager.getSize()
                    + manager.getResolvedSize();

            output.writeInt(totalTickets);

            // Save active tickets.
            for (int i = 0; i < manager.getSize(); i++) {
                writeTicket(output, manager.getTicketAt(i));
            }

            // Save resolved tickets.
            for (int i = 0; i < manager.getResolvedSize(); i++) {
                writeTicket(output, manager.getResolvedTicketAt(i));
            }
        }
    }

    // WRITE ONE TICKET
    private static void writeTicket(
            DataOutputStream output, Ticket ticket)
            throws IOException {

        if (ticket instanceof GeneralTicket) {

            GeneralTicket general = (GeneralTicket) ticket;

            output.writeUTF("GENERAL");
            output.writeUTF(ticket.getTicketId());
            output.writeUTF(ticket.getCustomerName());
            output.writeUTF(ticket.getDescription());
            output.writeUTF(ticket.getStatus());
            output.writeUTF(ticket.getPriority());
            output.writeUTF(general.getConcernType());

        } else if (ticket instanceof TechnicalTicket) {

            TechnicalTicket technical = (TechnicalTicket) ticket;

            output.writeUTF("TECHNICAL");
            output.writeUTF(ticket.getTicketId());
            output.writeUTF(ticket.getCustomerName());
            output.writeUTF(ticket.getDescription());
            output.writeUTF(ticket.getStatus());
            output.writeUTF(ticket.getPriority());
            output.writeUTF(technical.getDeviceOrSystem());
            output.writeUTF(technical.getTechnicalIssue());

        } else {
            throw new IOException("Unknown ticket type.");
        }
    }

    // LOAD TICKETS
    public static void loadTickets(TicketManager manager)
            throws IOException {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        TicketManager loadedTickets = new TicketManager();

        try (DataInputStream input = new DataInputStream(
                new BufferedInputStream(
                        new FileInputStream(file)))) {

            int totalTickets = input.readInt();

            if (totalTickets < 0) {
                throw new IOException("Invalid ticket count.");
            }

            for (int i = 0; i < totalTickets; i++) {

                String type = input.readUTF();
                String id = input.readUTF();
                String name = input.readUTF();
                String description = input.readUTF();
                String status = input.readUTF();
                String priority = input.readUTF();

                Ticket ticket;

                if (type.equals("GENERAL")) {

                    String concernType = input.readUTF();

                    ticket = new GeneralTicket(
                            id,
                            name,
                            description,
                            status,
                            concernType,
                            priority
                    );

                } else if (type.equals("TECHNICAL")) {

                    String device = input.readUTF();
                    String issue = input.readUTF();

                    ticket = new TechnicalTicket(
                            id,
                            name,
                            description,
                            status,
                            device,
                            issue,
                            priority
                    );

                } else {
                    throw new IOException("Invalid ticket type.");
                }

                if (!loadedTickets.addTicket(ticket)) {
                    throw new IOException("Duplicate ticket ID.");
                }
            }

        } catch (IllegalArgumentException ex) {
            throw new IOException("Invalid ticket data.", ex);
        }

        // Clear existing active tickets.
        while (manager.getSize() > 0) {
            Ticket ticket = manager.getTicketAt(0);
            manager.deleteTicket(ticket.getTicketId());
        }

        // Clear existing resolved tickets.
        while (manager.getResolvedSize() > 0) {
            Ticket ticket = manager.getResolvedTicketAt(0);
            manager.deleteTicket(ticket.getTicketId());
        }

        // Restore all loaded tickets.
        for (int i = 0; i < loadedTickets.getSize(); i++) {
            manager.addTicket(loadedTickets.getTicketAt(i));
        }

        for (int i = 0; i < loadedTickets.getResolvedSize(); i++) {
            manager.addTicket(
                    loadedTickets.getResolvedTicketAt(i));
        }
    }
}
