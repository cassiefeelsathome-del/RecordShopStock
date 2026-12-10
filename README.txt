## Getting Started

Record Maestro - CNIT 25501 pair project
    Team: Juna Marin, Lucky Kancharla
    
WHAT IT IS
    A desktop app for a Record shop's albums stock. Create, list, update and
    delete albums; the menu is kept in an Oracle database between runs.

HOW TO RUN
    1. Oracle must be running, with a user that can create a table.
    2. Copy db.properties.example to db.properties, next to the jar, and
    fill in url, user and password for your Oracle install.
    3. From the folder holding the jar, its lib folder and db.properties:
    java -cp "RecordShopStock.jar:ojdbc11.jar" recordmaestro.Main
    The first run creates the ALBUM table and adds ten sample Albums.

PERSISTENCE
    Oracle through JDBC (driver: lib/ojdbc11.jar). Table: ALBUM.
    To run without a database, swap the commented repository line in Main.

WHAT WORKS
    Create, Read, Update, Delete and Clear through the window; ids are
    assigned by Oracle; data survives a restart; every case in brief 2.6.

WHAT DOES NOT / KNOWN LIMITS
    - Deleting every Album and restarting reloads the ten sample albums.
    - Prices above 999.99 are refused (PRICE is NUMBER(5,2)).
    - POP ups are not consistent location
    - needs to have db.properties in order to save/find any albums
    - err

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default, which is hidden .


## Dependency Management

lib/ojdbc11.jar
