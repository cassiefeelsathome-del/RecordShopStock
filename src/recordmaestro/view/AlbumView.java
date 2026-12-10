package recordmaestro.view;

import recordmaestro.model.Album;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class AlbumView extends JFrame {
    /**
     * The window. It shows data and reports clicks, and decides nothing.
     * Unit 8 - inheritance: a AlbumView IS a JFrame, with our parts added.
     * Layer rule (brief 2.4): no java.sql here, and no repository is named.
     * Its widgets stay private; the Controller talks to it through methods.
    */
   private final JTextField titleField = new JTextField(20);
   private final JTextField artistField = new JTextField(20);
   private final JTextField priceField = new JTextField(8);
   private final JCheckBox inStock = new JCheckBox("Album is in stock");

    private final JButton createButton = new JButton("Create");
    private final JButton updateButton = new JButton("Update");
    private final JButton deleteButton = new JButton("Delete");
    private final JButton clearButton = new JButton("Clear");

    private final AlbumTableModel tableModel = new AlbumTableModel();
    private final JTable table = new JTable(tableModel);
    private final JLabel statusLabel = new JLabel(" ");

    public AlbumView() {
        super("Album Maestro"); // window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // brief 2.7
        setLayout(new BorderLayout(8, 8)); // set before adding
        // --- the table, in the middle: it takes all the spare room ---
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setMaxWidth(50);
        table.getColumnModel().getColumn(3).setMaxWidth(80);
        table.getColumnModel().getColumn(4).setMaxWidth(60);
        add(new JScrollPane(table), BorderLayout.CENTER);
        // --- the form, on the right: a label beside every field ---
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        form.setBorder(BorderFactory.createTitledBorder("Drink details"));
        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Artist:"));
        form.add(artistField);
        form.add(new JLabel("Price, e.g. 4.50:"));
        form.add(priceField);
        form.add(inStock);
        JPanel buttons = new JPanel(new GridLayout(2, 2, 4, 4));
        buttons.add(createButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        JPanel east = new JPanel(new BorderLayout(4, 4));
        east.add(form, BorderLayout.NORTH);
        east.add(buttons, BorderLayout.SOUTH);
        add(east, BorderLayout.EAST);

        // --- the status line, along the bottom ---
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT));
        south.add(statusLabel);
        add(south, BorderLayout.SOUTH);
        getRootPane().setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setSize(900, 450); // sensible start size
        setLocationRelativeTo(null); // centre on screen
    }

    // ===== Listeners: the Controller tells the View what to call =====
     public void addCreateListener(ActionListener listener) {
        createButton.addActionListener(listener);
    }

    public void addUpdateListener(ActionListener listener) {
        updateButton.addActionListener(listener); 
    }

    public void addDeleteListener(ActionListener listener) {
        deleteButton.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener) {
        clearButton.addActionListener(listener);
    }

    /** Runs the given code each time the user picks a different row. */
    public void addSelectionListener(Runnable listener) {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {    // ignore the mouse-drag events
                listener.run();
            }
        });
    }

    // ===== Reading the form: always plain text, never parsed here =====
    public String getTitleInput() {
        return titleField.getText(); 
    }
     public String getArtistInput() {
        return artistField.getText();
    }

    public String getPriceInput() {
        return priceField.getText();     // text only; the Controller parses it
    }

    public boolean InStockInput() {
        return inStock.isSelected();
    }

    // ===== Showing things =====
    public void showAlbums(List<Album> albums) {
        tableModel.setAlbums(albums);
    }
    /** The drink in the selected row, or null when no row is selected. */
    public Album getSelectedAlbum() {
        return tableModel.getAlbumAt(table.getSelectedRow());
    }
    public void fillForm(Album album) {
        titleField.setText(album.getTitle());
        artistField.setText(album.getArtist());
        priceField.setText(String.format("%.2f", album.getPrice()));
        inStock.setSelected(album.isInStock());
    }

    /** Empties the form and deselects the table. Stored data is untouched. */
    public void clearForm() {
        table.clearSelection();
        titleField.setText("");
        artistField.setText("");
        priceField.setText("");
        inStock.setSelected(false);
        titleField.requestFocusInWindow();
    }

    public void showMessage(String message) {
        statusLabel.setForeground(new Color(0, 110, 0));
        statusLabel.setText(message);
    }

    public void showError(String message) {
        statusLabel.setForeground(Color.RED.darker());
        statusLabel.setText(message);
    }
    
    /** A pop-up for problems the user must not miss, such as no database. */
    public void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Record Maestro",
            JOptionPane.ERROR_MESSAGE);
    }

    /** Asks a yes/no question; true only if the user clicks Yes. */
    public boolean confirm(String question) {
        int answer = JOptionPane.showConfirmDialog(this, question,
                "Please confirm", JOptionPane.YES_NO_OPTION);
        return answer == JOptionPane.YES_OPTION;
    }
    

}
