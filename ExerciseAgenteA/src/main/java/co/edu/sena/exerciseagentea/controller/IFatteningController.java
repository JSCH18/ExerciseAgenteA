/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Fattening;
import co.edu.sena.exerciseagentea.model.Line;
import java.util.List;

/**
 * Fecha: 29/10/2026
 * @author afescobarv
 * Objetivo: interface controlador linea
 */
public interface IFatteningController {
    public void insert(Fattening fattening) throws Exception;
    public void update(Fattening fattening) throws Exception;
    public void delete(int id) throws Exception;
    public Fattening find(int id) throws Exception;
    public List<Fattening> findAll() throws Exception;
}