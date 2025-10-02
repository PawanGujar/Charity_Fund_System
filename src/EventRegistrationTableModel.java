import javax.swing.table.AbstractTableModel;
import java.util.List;

public class EventRegistrationTableModel extends AbstractTableModel {

    private String[] columnNames = {"Registration ID", "Event ID", "Donor ID", "Registration Date"};
    private List<EventRegistration> registrations;

    public EventRegistrationTableModel(EventRegistrationDAO registrationDAO) {
        try {
            this.registrations = registrationDAO.getAllRegistrations();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getRowCount() {
        return registrations != null ? registrations.size() : 0;
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        EventRegistration registration = registrations.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return registration.getRegistrationId();
            case 1:
                return registration.getEventId();
            case 2:
                return registration.getDonorId();
            case 3:
                return registration.getRegistrationDate();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}