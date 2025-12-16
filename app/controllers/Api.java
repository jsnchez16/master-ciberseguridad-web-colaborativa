package controllers;

import com.google.gson.JsonObject;
import models.User;
import play.mvc.Controller;

public class Api extends Controller {

    public static void removeAllUsers() {

        // Bloquear acceso directo
        if (session.get("user") == null) {
            forbidden("Unauthorized");
        }

        User.removeAll();

        JsonObject response = new JsonObject();
        response.addProperty("status", "ok");
        renderJSON(response);
    }
}
