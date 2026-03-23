package API;

import DAO.PhieuThueDAO;
import Model.PhieuThue;
import com.google.gson.Gson;

import java.util.List;

import static spark.Spark.*;

public class PhieuThueAPI {
    public static void main(String[] args) {
        port(8080);
        exception(Exception.class, (e, req, res) -> {
            e.printStackTrace(); // ✅ in lỗi thật ra console
            res.status(500);
            res.type("application/json");
            res.body("{\"error\":\"" + e.getMessage() + "\"}");
        });


        Gson gson = new Gson();
        PhieuThueDAO dao = new PhieuThueDAO();

        // CORS cho Postman/các tool gọi
        before((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            res.header("Access-Control-Allow-Headers", "Content-Type,Authorization");
        });
        options("/*", (req, res) -> "OK");

        // GET list
        get("/api/phieuthue", (req, res) -> {
            res.type("application/json");
            List<PhieuThue> list = dao.findAll();
            return gson.toJson(list);
        });

        // POST insert
        post("/api/phieuthue", (req, res) -> {
            res.type("application/json");
            PhieuThue p = gson.fromJson(req.body(), PhieuThue.class);
            dao.insert(p);
            return "{\"message\":\"insert success\"}";
        });

        // PUT update
        put("/api/phieuthue/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            PhieuThue p = gson.fromJson(req.body(), PhieuThue.class);
            p.setMaPhieu(id);
            dao.update(p);
            return "{\"message\":\"update success\"}";
        });

        // DELETE
        delete("/api/phieuthue/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            dao.delete(id);
            return "{\"message\":\"delete success\"}";
        });
    }
}
