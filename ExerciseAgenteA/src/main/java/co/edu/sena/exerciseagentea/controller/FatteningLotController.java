/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.db.DBFatteningLot;
import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

public class FatteningLotController implements IFatteningLotController {

    private DBFatteningLot dbFatteningLot;

    public FatteningLotController() {
        dbFatteningLot = new DBFatteningLot();
    }

    @Override
    public void save(FatteningLot fatteningLot) {
        dbFatteningLot.insert(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) {
        dbFatteningLot.update(fatteningLot);
    }

    @Override
    public void delete(int id) {
        dbFatteningLot.delete(id);
    }

    @Override
    public FatteningLot findById(int id) {
        return dbFatteningLot.find(id);
    }

    @Override
    public List<FatteningLot> findAll() {
        return dbFatteningLot.findAll();
    }

}
