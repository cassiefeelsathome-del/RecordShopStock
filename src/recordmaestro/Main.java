package recordmaestro;

import recordmaestro.controller.AlbumController;
import recordmaestro.model.AlbumRepository;
import recordmaestro.model.InMemoryRecordRepository;
import recordmaestro.model.PersistentRecordRepository;
import recordmaestro.view.AlbumView;
import javax.swing.SwingUtilities;

/**
* Milestone 4: starts the Swing application, now with a database.
* Unit 12 - every Swing object is built on the event dispatch thread,
* inside SwingUtilities.invokeLater (brief 2.5).
*/
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AlbumRepository repo = new PersistentRecordRepository();
            // CoffeeRepository repo = new InMemoryCoffeeRepository();
            // ^ the only line that changes. Swap them back for the demo
            // fallback if the database will not open (brief 2.2).
            AlbumView view = new AlbumView();
            new AlbumController(repo, view);
            view.setVisible(true);
        });
    }   
}
