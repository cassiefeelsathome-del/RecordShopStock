package recordmaestro;

import recordmaestro.controller.ItemController;
import recordmaestro.model.ItemRepository;
import recordmaestro.model.InMemoryItemRepository;
import recordmaestro.view.ItemView;
import javax.swing.SwingUtilities;

/**
 * Milestone 3: starts the Swing application.
 * Unit 12 - every Swing object is built on the event dispatch thread,
 * inside SwingUtilities.invokeLater (brief 2.5).
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ItemRepository repo = new InMemoryItemRepository();
            // In M4 the line above becomes:
            // AlbumRepository repo = new PersistentAlbumRepository();
            ItemView view = new ItemView();
            new ItemController(repo, view);
            view.setVisible(true);
        });
    }
}
