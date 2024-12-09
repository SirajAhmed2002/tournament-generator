package com.zhaw.it.pm3.tournamentgenerator.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.persons.Administrator;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.util.ObservableListTypeAdapter;
import javafx.collections.ObservableList;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UserDataManager {

    private static final String USERS_FILE = "src/main/resources/users.json";
    private static final Gson gson = new Gson();

    /**
     * Load the list of all administrators from the JSON file.
     * If the file does not exist or is empty, returns an empty list.
     */
    public static List<Administrator> loadUsers() {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        // Use the Gson with the registered adapter
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(new TypeToken<ObservableList<Player>>() {}.getType(), new ObservableListTypeAdapter())
                .create();

        try (FileReader reader = new FileReader(file)) {
            Type userListType = new TypeToken<List<Administrator>>() {}.getType();
            List<Administrator> admins = gson.fromJson(reader, userListType);
            return admins != null ? admins : new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Save the given list of administrators to the JSON file.
     */
    public static void saveUsers(List<Administrator> users) {
        try (FileWriter writer = new FileWriter(USERS_FILE)) {
            gson.toJson(users, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Add or update a user (admin) in the JSON file.
     * If a user with the same username exists, update them; otherwise, add a new one.
     */
    public static void addOrUpdateUser(Administrator admin) {
        List<Administrator> users = loadUsers();

        boolean userFound = false;
        for (Administrator u : users) {
            if (u.getName().equals(admin.getName())) {
                u.setPassword(admin.getPassword());
                u.setSenderEmail(admin.getSenderEmail());
                u.setSenderPassword(admin.getSenderPassword());
                userFound = true;
                break;
            }
        }

        if (!userFound) {
            users.add(admin);
        }

        saveUsers(users);
    }

    /**
     * Validate credentials by checking the JSON file.
     */
    public static boolean validateCredentials(String username, String password) {
        List<Administrator> users = loadUsers();
        return users.stream().anyMatch(u -> u.getName().equals(username) && u.getPassword().equals(password));
    }
}
