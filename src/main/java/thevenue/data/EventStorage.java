package thevenue.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;

public class EventStorage {

    public static ObservableList<String> events =
            FXCollections.observableArrayList();

    private static final String FILE_NAME =
            "src/main/resources/thevenue/events.txt";

    static {

        loadEvents();
    }

    public static void addEvent(String event) {

        events.add(event);

        saveEvents();
    }

    public static void removeEvent(String event) {

        events.remove(event);

        saveEvents();
    }

    private static void saveEvents() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (String event : events) {

                writer.write(event);

                writer.newLine();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    private static void loadEvents() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                events.add(line);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}