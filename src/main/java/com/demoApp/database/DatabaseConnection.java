package com.demoApp.database;

import com.demoApp.config.AppSecrets;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import shadow.org.bson.Document;

public class DatabaseConnection {

    static String DB_USERNAME = AppSecrets.getSecretData("MONGO_DB_USERNAME", "en", "US");
    static String DB_PASSWORD = AppSecrets.getSecretData("MONGO_DB_PASSWORD", "en", "US");
    

    static String connectionString ="mongodb+srv://USERNAME:PASSWORD@cluster0.guodxye.mongodb.net/?appName=Cluster0";
   

    static ServerApi serverApi = ServerApi.builder()
            .version(ServerApiVersion.V1)
            .build();

    static MongoClientSettings settings = MongoClientSettings.builder()
            .applyConnectionString(new ConnectionString(connectionString))
            .serverApi(serverApi)
            .build();

    static MongoClient mongoClient = MongoClients.create(settings);
    static MongoDatabase database = mongoClient.getDatabase("mydatabase");
    static MongoCollection<Document> c = database.getCollection("users");


    // Fetch user for login
    public static Document userLogin(String email) {
        try {
            Document filter = new Document("userEmail", email);
            return c.find(filter).first();
        } catch (Exception e) {
            return null;
        }
    }


    // Verify User
    public static boolean verifyUser(String email) {
        try {
            Document filter = new Document("userEmail", email);
            Document update = new Document("$set", new Document("isVerified", true));
            c.findOneAndUpdate(filter, update);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    // Register User
    public static boolean insertUserData(String fName, String lName, String phone,
                                         String userMail, String userPwd) {
        try {
            Document userCheck = new Document("userEmail", userMail);
            Document exists = c.find(userCheck).first();
            if (exists != null) {
                return false;
            }

            c.insertOne(new Document("firstName", fName)
                    .append("lastName", lName)
                    .append("phone", phone)
                    .append("userEmail", userMail)
                    .append("userPassword", userPwd)
                    .append("isVerified", false));

            return true;

        } catch (Exception e) {
        	e.printStackTrace();
            return false;
        }
    }
}



