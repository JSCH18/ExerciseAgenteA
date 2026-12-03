/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

public interface IFatteningLotController {

    public void save(FatteningLot fatteningLot);

    public void update(FatteningLot fatteningLot);

    public void delete(int id);

    public FatteningLot findById(int id);

    public List<FatteningLot> findAll();

}