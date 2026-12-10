package recordmaestro.controller;

import recordmaestro.model.Album;
import recordmaestro.model.AlbumRepository;
import recordmaestro.view.AlbumView;
import java.util.ArrayList;
import java.util.List;

/**
 * The only class that knows both the model and the view (brief 2.4).
 * The View reports a click; the Controller reads the form, asks the
 * repository to do the work, and tells the View what to show next.
 */
public class AlbumController {

    // Unit 8 - polymorphism: declared as the interface, never the class.
    private final AlbumRepository repository;
    private final AlbumView view;

    public AlbumController(AlbumRepository repository, AlbumView view) {
        this.repository = repository;
        this.view = view;

        // Lambdas (Unit 11): "when Create is clicked, run createAlbum()".
        view.addCreateListener(e -> createAlbum());
        view.addUpdateListener(e -> updateAlbum());
        view.addDeleteListener(e -> deleteAlbum());
        view.addClearListener(e -> clearForm());
        view.addSelectionListener(this::showSelectedAlbum);

        try{
            loadSampleAlbumsIfEmpty();
            refreshTable();
            view.showMessage("Ready. " + repository.findAll().size() + " albums loaded.");
        }catch (IllegalStateException e) {
            // Brief 2.6: say plainly what failed; do not pretend the data loaded.
            reportFailure(e);
            view.showErrorDialog(e.getMessage()
                + "\nThe window will open, but nothing can be saved until"
                + "\nthe database can be reached.");
        }
    }

    

    // ===== The four operations, plus Clear =====

    private void createAlbum() {
        Album album = readForm(0);        // 0 = new, so save() creates
        if (album == null) {
            return;                             // readForm already told the user
        }

        try{
            Album saved = repository.save(album);
            refreshTable();
            view.clearForm();
            view.showMessage("Saved " + saved.getTitle() + " as #" + saved.getId() + ".");
        } catch (IllegalStateException e) {
            reportFailure(e); // the form keeps what was typed
        }
    }

    private void updateAlbum() {
        Album selected = view.getSelectedAlbum();
        if (selected == null) {
            view.showError("Nothing selected. Click a album in the table first.");
            return;
        }
        Album changed = readForm(selected.getId());   // same id: save() replaces
        if (changed == null) {
            return;                                         // readForm already told the user
        }
        repository.save(changed);
        refreshTable();
        view.clearForm();
        view.showMessage("Updated #" + changed.getId() + " " + changed.getTitle() + ".");
    }

    private void deleteAlbum() {
        Album selected = view.getSelectedAlbum();
        if (selected == null) {
            view.showError("Nothing selected. Click a album in the table first.");
            return;
        }
        if (!view.confirm("Delete #" + selected.getId() + " " + selected.getTitle() + "?")) {
            view.showMessage("Delete cancelled. Nothing was changed.");
            return;
        }
        repository.deleteById(selected.getId());
        refreshTable();
        view.clearForm();
        view.showMessage("Deleted " + selected.getTitle() + ".");
    }

    private void clearForm() {
        view.clearForm();
        view.showMessage("Form cleared. Nothing stored was changed.");
    }

    /** Runs when the user clicks a row: copy that album into the form. */
    private void showSelectedAlbum() {
        Album selected = view.getSelectedAlbum();
        if (selected != null) {
            view.fillForm(selected);
            view.showMessage("Selected #" + selected.getId() + ". Edit, then Update or Delete.");
        }
    }

    // ===== Helpers =====

    /**
     * Turns the form's text into a Album, or returns null after
     * telling the user what is wrong. The form is left as it is, so the
     * user keeps everything they typed (brief 2.6). This is M2's tryCreate.
     */
    private Album readForm(int id) {
        String priceText = view.getPriceInput().trim();
        if (priceText.isEmpty()) {
            view.showError("Price is required.");
            return null;
        }
        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            view.showError("Price must be a number, for example 24.99.");
            return null;
        }
        try {
            // The entity's setters check the name, type and negative price.
            return new Album(id, view.getTitleInput(), view.getArtistInput(),
                    price, view.InStockInput());
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
            return null;
        }
    }

    /**
    * The user gets the plain message in the status line; the programmer
    * gets the technical cause in the Output window. Nothing is pretended.
    */
    private void reportFailure(IllegalStateException e) {
        view.showError(e.getMessage() + " Nothing was changed.");
        System.err.println("Storage problem: " + e.getMessage() + " Cause: "
            + e.getCause());
    }

    private void refreshTable() {
        view.showAlbums(repository.findAll());
    }

    /** An empty store gets the ten sample albums, so the table is never blank. */
    private void loadSampleAlbumsIfEmpty() {
        if (repository.findAll().isEmpty()) {
            for (Album album : sampleAlbums()) {
                repository.save(album);
            }
        }
    }

    /** Ten seed albums (brief 4.2: seed data). */
    private List<Album> sampleAlbums() {
        List<Album> list = new ArrayList<>();
        list.add(new Album("Kind of Blue", "Miles Davis", 24.99, true));
        list.add(new Album("Rumours", "Fleetwood Mac", 27.99, true));
        list.add(new Album("Abbey Road", "The Beatles", 29.99, true));
        list.add(new Album("Thriller", "Michael Jackson", 22.50, true));
        list.add(new Album("Blue", "Joni Mitchell", 25.00, false));
        list.add(new Album("Purple Rain", "Prince", 26.50, true));
        list.add(new Album("Nevermind", "Nirvana", 23.99, false));
        list.add(new Album("Seed of a Seed", "Haley Hendriyx", 34.99, true));
        list.add(new Album("Lemonade", "Beyonce", 31.00, false));
        list.add(new Album("A Love Supreme", "John Coltrane", 21.75, true));
        return list;
    }
}
