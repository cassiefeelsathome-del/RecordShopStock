/**
* View layer: AlbumView (extends JFrame) and AlbumTableModel
* (extends AbstractTableModel). Shows data and reports clicks.
* Rule (brief 2.4): nothing here imports java.sql or names a repository
* class.
* @author Juna
* @author Lucky
*/

package recordmaestro.view;

import recordmaestro.model.Album;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
* Tells the JTable what to show: one row per drink, one column per field.
* Unit 8 - inheritance for a real reason: AbstractTableModel already does
* the bookkeeping; we supply only the methods that are about drinks.
*/

public class AlbumTableModel extends AbstractTableModel {

    private static final String[] COLUMN = {"id", "title", "artist", "price", "inStock"};

    private List<Album> albums = new ArrayList<>();

    public Album getAlbumAt(int row){
        if (row < 0 || row >= albums.size()){
            return null;
        }
        return albums.get(row);
    }

    /** Replaces every row, then tells the JTable to redraw itself. */
    public void setAlbums(List<Album> newAlbums) {
        albums = new ArrayList<>(newAlbums);   // our own copy - Unit 7
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return albums.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMN.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMN[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 0 ){
            return Integer.class;
        } else if ( columnIndex == 4 ){
            return Boolean.class;
        }
            return String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Album d = albums.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return d.getId();
            case 1:
                return d.getTitle();
            case 2:
                return d.getArtist();
            case 3:
                return String.format("$%.2f", d.getPrice());
            case 4:
                return d.isInStock();
            default:
                return "";
        }
    
    }


}