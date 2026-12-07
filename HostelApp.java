import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class HostelApp extends JFrame {
    private final HostelManager manager;
    private final DefaultTableModel tableModel;
    private final JTable roomTable;

    public HostelApp(HostelManager manager) {
        this.manager = manager;
        setTitle("Hostel Room Allocation");
        setSize(620, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(new Object[]{"Room Number", "Status", "Student Name"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        roomTable = new JTable(tableModel);
        roomTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        JLabel heading = new JLabel("Hostel Room Allocation System - Semester Project");
        add(heading, BorderLayout.NORTH);
        add(new JScrollPane(roomTable), BorderLayout.CENTER);

        JButton bookButton = new JButton("Book Room");
        JButton blockButton = new JButton("Block Room");
        JButton unblockButton = new JButton("Unblock Room");
        JButton releaseButton = new JButton("Release Room");
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(bookButton);
        buttons.add(blockButton);
        buttons.add(unblockButton);
        buttons.add(releaseButton);
        add(buttons, BorderLayout.SOUTH);

        bookButton.addActionListener(event -> bookSelectedRoom());
        blockButton.addActionListener(event -> changeSelectedRoom("block"));
        unblockButton.addActionListener(event -> changeSelectedRoom("unblock"));
        releaseButton.addActionListener(event -> changeSelectedRoom("release"));

        refreshTable();
    }

    private Room getSelectedRoom() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room first.");
            return null;
        }
        int roomNumber = (int) tableModel.getValueAt(selectedRow, 0);
        return manager.findRoom(roomNumber);
    }

    private void bookSelectedRoom() {
        Room room = getSelectedRoom();
        if (room == null) {
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter student name:");
        if (name == null) {
            return;
        }
        if (room.book(name)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Room booked successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "This room is not available or the name is empty.");
        }
    }

    private void changeSelectedRoom(String action) {
        Room room = getSelectedRoom();
        if (room == null) {
            return;
        }
        boolean changed;
        if (action.equals("block")) {
            changed = room.block();
        } else if (action.equals("unblock")) {
            changed = room.unblock();
        } else {
            changed = room.release();
        }

        refreshTable();
        if (changed) {
            JOptionPane.showMessageDialog(this, "Room updated successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "That action is not allowed for the room's current status.");
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Room room : manager.getRooms()) {
            tableModel.addRow(new Object[]{
                room.getRoomNumber(),
                room.getStatus(),
                room.getStudentName()
            });
        }
    }
}

