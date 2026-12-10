package recordmaestro;

import recordmaestro.controller.AlbumController;
import recordmaestro.model.AlbumRepository;
import recordmaestro.model.InMemoryRecordRepository;
import recordmaestro.view.AlbumView;
import javax.swing.SwingUtilities;

/**
 * Milestone 3: starts the Swing application.
 * Unit 12 - every Swing object is built on the event dispatch thread,
 * inside SwingUtilities.invokeLater (brief 2.5).
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AlbumRepository repo = new InMemoryRecordRepository();
            // In M4 the line above becomes:
            // AlbumRepository repo = new PersistentAlbumRepository();
            AlbumView view = new AlbumView();
            new AlbumController(repo, view);
            view.setVisible(true);
        });
    }
}
