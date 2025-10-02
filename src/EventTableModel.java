import javax.swing.table.AbstractTableModel;
import java.util.List;

public class EventTableModel extends AbstractTableModel {

    private String[] columnNames = {"Event ID", "Event Name", "Description", "Date", "Location"};
    private List<Event> events;

    public EventTableModel(EventDAO eventDAO) {
        try {
            this.events = eventDAO.getAllEvents();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getRowCount() {
        return events != null ? events.size() : 0;
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Event event = events.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return event.getEventId();
            case 1:
                return event.getName();
            case 2:
                return event.getDescription();
            case 3:
                return event.getDate();
            case 4:
                return event.getLocation();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}