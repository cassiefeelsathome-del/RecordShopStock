package recordmaestro;

import recordmaestro.controller.ItemController;
import recordmaestro.model.ItemRepository;
import recordmaestro.model.PersistentItemRepository;
import recordmaestro.view.ItemView;
import javax.swing.SwingUtilities;

/**
* Milestone 4: starts the Swing application, now with a database.
* Unit 12 - every Swing object is built on the event dispatch thread,
* inside SwingUtilities.invokeLater (brief 2.5).
*/
public class ConsoleMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ItemRepository repo = new PersistentItemRepository();
            // CoffeeRepository repo = new InMemoryCoffeeRepository();
            // ^ the only line that changes. Swap them back for the demo
            // fallback if the database will not open (brief 2.2).
            ItemView view = new ItemView();
            new ItemController(repo, view);
            view.setVisible(true);
        });
    }   
}
