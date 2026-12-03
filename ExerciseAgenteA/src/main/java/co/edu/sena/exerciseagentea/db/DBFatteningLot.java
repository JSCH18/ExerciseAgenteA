/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.model.Shed;
import co.edu.sena.exerciseagentea.utils.MessageUtils;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;


/**
 * Fecha: 25/11/2026
 * @author JSCH18
 * Objetivo: 
 */


public class DBFatteningLot extends DBConnection {

    public void insert(FatteningLot fatteningLot) {
        try {
            connect();

            String sql = "INSERT INTO fattening_lot "
                    + "(lot_code, birthdate, density, initial_number, "
                    + "final_number, initial_weight, line_id, shed_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, String.valueOf(fatteningLot.getLotCode()));
            ps.setDate(2, Date.valueOf(fatteningLot.getBirthdate()));
            ps.setInt(3, fatteningLot.getDensity());
            ps.setInt(4, fatteningLot.getInitialNumber());
            ps.setInt(5, fatteningLot.getFinalNumber());
            ps.setInt(6, fatteningLot.getInitialWeight());
            ps.setInt(7, fatteningLot.getLine().getId());
            ps.setInt(8, fatteningLot.getShed().getId());

            ps.executeUpdate();
            ps.close();

        } catch (SQLException | IllegalArgumentException e) {
            MessageUtils.getInstance().showError(
                    "Error insertando lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void update(FatteningLot fatteningLot) {
        try {
            connect();

            String sql = "UPDATE fattening_lot SET "
                    + "lot_code = ?, birthdate = ?, density = ?, "
                    + "initial_number = ?, final_number = ?, "
                    + "initial_weight = ?, line_id = ?, shed_id = ? "
                    + "WHERE id = ?";

            PreparedStatement ps = connection.prepareStatement(sql);

            int position = 0;

            ps.setString(++position, String.valueOf(fatteningLot.getLotCode()));
            ps.setDate(++position, Date.valueOf(fatteningLot.getBirthdate()));
            ps.setInt(++position, fatteningLot.getDensity());
            ps.setInt(++position, fatteningLot.getInitialNumber());
            ps.setInt(++position, fatteningLot.getFinalNumber());
            ps.setInt(++position, fatteningLot.getInitialWeight());
            ps.setInt(++position, fatteningLot.getLine().getId());
            ps.setInt(++position, fatteningLot.getShed().getId());
            ps.setInt(++position, fatteningLot.getId());

            ps.executeUpdate();
            ps.close();

        } catch (SQLException | IllegalArgumentException e) {
            MessageUtils.getInstance().showError(
                    "Error actualizando lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void delete(int id) {
        try {
            connect();

            String sql = "DELETE FROM fattening_lot WHERE id = ?";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError(
                    "Error eliminando lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public List<FatteningLot> findAll() {
        List<FatteningLot> list = new ArrayList<>();

        try {
            connect();

            String sql = "SELECT * FROM fattening_lot";
            statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                FatteningLot fatteningLot = new FatteningLot();

                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(
                        Integer.parseInt(resultSet.getString("lot_code")));
                fatteningLot.setBirthdate(
                        resultSet.getDate("birthdate").toString());
                fatteningLot.setDensity(resultSet.getInt("density"));
                fatteningLot.setInitialNumber(
                        resultSet.getInt("initial_number"));
                fatteningLot.setFinalNumber(
                        resultSet.getInt("final_number"));
                fatteningLot.setInitialWeight(
                        resultSet.getInt("initial_weight"));

                Line line = new Line();
                line.setId(resultSet.getInt("line_id"));
                fatteningLot.setLine(line);

                Shed shed = new Shed();
                shed.setId(resultSet.getInt("shed_id"));
                fatteningLot.setShed(shed);

                list.add(fatteningLot);
            }

            resultSet.close();

        } catch (SQLException | NumberFormatException e) {
            MessageUtils.getInstance().showError(
                    "Error consultando lotes: " + e.getMessage());
        } finally {
            disconnect();
        }

        return list;
    }

    public FatteningLot find(int id) {
        FatteningLot fatteningLot = null;

        try {
            connect();

            String sql = "SELECT * FROM fattening_lot WHERE id = ?";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                fatteningLot = new FatteningLot();

                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(
                        Integer.parseInt(resultSet.getString("lot_code")));
                fatteningLot.setBirthdate(
                        resultSet.getDate("birthdate").toString());
                fatteningLot.setDensity(resultSet.getInt("density"));
                fatteningLot.setInitialNumber(
                        resultSet.getInt("initial_number"));
                fatteningLot.setFinalNumber(
                        resultSet.getInt("final_number"));
                fatteningLot.setInitialWeight(
                        resultSet.getInt("initial_weight"));

                Line line = new Line();
                line.setId(resultSet.getInt("line_id"));
                fatteningLot.setLine(line);

                Shed shed = new Shed();
                shed.setId(resultSet.getInt("shed_id"));
                fatteningLot.setShed(shed);
            }

            resultSet.close();
            ps.close();

        } catch (SQLException | NumberFormatException e) {
            MessageUtils.getInstance().showError(
                    "Error buscando lote: " + e.getMessage());
        } finally {
            disconnect();
        }

        return fatteningLot;
    }
}