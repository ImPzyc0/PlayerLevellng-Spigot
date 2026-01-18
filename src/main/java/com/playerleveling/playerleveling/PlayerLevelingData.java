package com.playerleveling.playerleveling;

import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.Bukkit;
import org.mariuszgromada.math.mxparser.Argument;
import org.mariuszgromada.math.mxparser.Expression;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class PlayerLevelingData {

    //Static methods to add profiles/save/get/set data in mysql
    //I made this static as this plugin will 100% only connect to 1 database, and the static methods will shorten the code by a lot

    private static final String formula = ((PlayerLeveling) Bukkit.getServer().getPluginManager().getPlugin("PlayerLevelling")).getInstance().getConfig().getString("formula");
    private static final int maxLevel = ((PlayerLeveling) Bukkit.getServer().getPluginManager().getPlugin("PlayerLevelling")).getInstance().getConfig().getInt(("level-limit"));


    private static HikariDataSource hikari;

    public static void connectViaPlugin(){

        PlayerLeveling instance = ((PlayerLeveling) Bukkit.getServer().getPluginManager().getPlugin("PlayerLevelling")).getInstance();

        String HOST = instance.getConfig().getString("host");
        int PORT = instance.getConfig().getInt("port");
        String DATABASE = instance.getConfig().getString("database");
        String USERNAME = instance.getConfig().getString("username");
        String PASSWORD = instance.getConfig().getString("password");

        hikari = new HikariDataSource();
        hikari.setDataSourceClassName("com.mysql.cj.jdbc.MysqlDataSource");

        hikari.addDataSourceProperty("serverName", HOST);
        hikari.addDataSourceProperty("port", PORT);
        hikari.addDataSourceProperty("databaseName", DATABASE);
        hikari.addDataSourceProperty("user", USERNAME);
        hikari.addDataSourceProperty("password", PASSWORD);

    }

    public static boolean isConnected() {return hikari != null;}

    public static void disconnect(){
        hikari.close();
    }

    public static void addPlayer(UUID id) {

          try(Connection connection1 = hikari.getConnection();
              PreparedStatement statement1 = connection1.prepareStatement("INSERT INTO level (ID, UUID, EXP, LEVEL) VALUES (" +
                        "default," +
                         "'"+ id+"',"+
                        0+","
                        +1+");")){
                    statement1.executeUpdate();

          }catch (SQLException x){
                    x.printStackTrace();
          }
    }

    public static boolean playerInDatabase(UUID id){

        try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT EXP FROM level WHERE UUID=?;")){
            statement.setString(1, id.toString());

            ResultSet rs = statement.executeQuery();
            if(rs.next()){
                return true;
            }

        }catch(SQLException x){
            x.printStackTrace();
        }
        return false;
    }

    public static double getExp(UUID id){
        if(isConnected()){
            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT EXP FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return rs.getDouble("EXP");

            }catch(SQLException x){
                x.printStackTrace();
            }
        }else{
            connectViaPlugin();

            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT EXP FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return rs.getDouble("EXP");

            }catch(SQLException x){
                x.printStackTrace();
            }

            disconnect();
        }


        return 0;
    }

    public static void setExp(UUID id, double exp){
        if(isConnected()){
            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE level SET EXP = ? WHERE UUID = '"+id.toString()+"';")){

                statement.setDouble(1, exp);
                statement.executeUpdate();

            }catch(SQLException x){
                x.printStackTrace();
            }
            boolean executeLevelUpEvent = false;

            if(calculateLevel(exp) > getLevel(id)){

                executeLevelUpEvent = true;

            }

            setLevel(id, calculateLevel(exp));

            //the level up event
            if(executeLevelUpEvent) PlayerLeveling.getInstance().getApiInstance().internalPlayerLevelUpEvent(id, calculateLevel(exp));

        }else{
            connectViaPlugin();

            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE level SET EXP = ? WHERE UUID = '"+id.toString()+"';")){

                statement.setDouble(1, exp);
                statement.executeUpdate();

            }catch(SQLException x){
                x.printStackTrace();
            }

            boolean executeLevelUpEvent = false;

            if(calculateLevel(exp) > getLevel(id)){

                executeLevelUpEvent = true;

            }

            setLevel(id, calculateLevel(exp));

            //the level up event
            if(executeLevelUpEvent) PlayerLeveling.getInstance().getApiInstance().internalPlayerLevelUpEvent(id, calculateLevel(exp));

            disconnect();
        }

    }

    public static void setLevel(UUID id, int level){

        if(isConnected()){
            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE level SET LEVEL = ? WHERE UUID = '"+id.toString()+"';")){

                statement.setInt(1, level);
                statement.executeUpdate();

            }catch(SQLException x){
                x.printStackTrace();
            }
        }else{
            connectViaPlugin();

            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE level SET LEVEL = ? WHERE UUID = '"+id.toString()+"';")){

                statement.setInt(1, level);
                statement.executeUpdate();

            }catch(SQLException x){
                x.printStackTrace();
            }

            disconnect();
        }

    }

    public static int getLevel(UUID id){

        if(isConnected()){
            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT LEVEL FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return rs.getInt("LEVEL");

            }catch(SQLException x){
                x.printStackTrace();
            }
        }else{
            connectViaPlugin();

            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT LEVEL FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return rs.getInt("LEVEL");

            }catch(SQLException x){
                x.printStackTrace();
            }

            disconnect();
        }

        return 1;

    }


    public static int getNextLevel(UUID id) {

        if(isConnected()){
            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT LEVEL FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return Math.min(rs.getInt("LEVEL") + 1, maxLevel);

            }catch(SQLException x){
                x.printStackTrace();
            }
        }else{
            connectViaPlugin();

            try(Connection connection = hikari.getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT LEVEL FROM level WHERE UUID = '"+id.toString()+"';")){

                ResultSet rs = statement.executeQuery();
                rs.next();
                return Math.min(rs.getInt("LEVEL") + 1, maxLevel);

            }catch(SQLException x){
                x.printStackTrace();
            }

            disconnect();
        }

        return 1;

    }

    //Method for the level

    private static int calculateLevel(double exp){

        int level = 1;

        for(int i = 1; i<=maxLevel; i++){

            Argument a = new Argument("level = "+ i);

            Expression e = new Expression(formula, a);

            if(exp >= e.calculate()) level = i;
        }

        return level;
    }

    //Method for the Placeholders

    public static double calculateExpOverLevel(double exp){
        int level = calculateLevel(exp);

        Argument a = new Argument("level = "+ (level+1));

        double neededToNextLevel = new Expression(formula, a).calculate();

        return neededToNextLevel-exp;
    }

    public static double calculateExpAtLevel(double exp){

        int level = calculateLevel(exp);

        Argument a = new Argument("level = "+ level);

        double neededForActualLevel = new Expression(formula, a).calculate();

        if(level == 1){
            exp = exp+neededForActualLevel;
        }

        return exp-neededForActualLevel;

    }
}
