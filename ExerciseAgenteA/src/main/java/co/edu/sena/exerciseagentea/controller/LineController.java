/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.controller.ILineController;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.persistence.LineFacade;

import java.util.List;


/**
 * Fecha: 03 / 12 / 2026
 * @author Juan Sebastian Caro Henao
 * Objetivo: controlador linea
 */
public class LineController implements ILineController {
    private LineFacade LineFacade = new LineFacade();
    

    @Override
    public void insert(Line Line) throws Exception {
        if(Line == null)
        {
            throw new Exception("La Línea está vacía");
        }
        
        if("".equals(Line.getName()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        LineFacade.create(Line);
    }

    @Override
    public void update(Line line) throws Exception {
        if(line == null)
        {
            throw new Exception("La Línea está vacía");
        }
        
        if(line.getId() == 0)
        {
            throw new Exception("El Id es obligatorio");
        }
        
        if("".equals(line.getName()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        //verificar existencia de la linea a actualizar
        Line lineExist = find(line.getId());
        if(lineExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        LineFacade.edit(line);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        //verificar existencia de la linea a eliminar
        Line lineExist = find(id);
        if(lineExist == null)
        {
            throw new Exception("No existe el registro a eliminar");
        }
        
        LineFacade.remove(lineExist);
    }

    @Override
    public Line find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return (Line) LineFacade.find(id);
    }

    @Override
     public List<Line> findAll() throws Exception {
        return LineFacade.findAll();
                
    }
    
}