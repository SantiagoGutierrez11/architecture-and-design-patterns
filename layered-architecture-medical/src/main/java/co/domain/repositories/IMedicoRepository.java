/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.domain.repositories;

import co.domain.entities.Medico;
import java.util.List;

/**
 *
 * @author santi
 */
public interface IMedicoRepository {
    public boolean save(Medico medico);
    public List<Medico> findAll(); 
    public void update(Medico entity);
    public void delete(int id);


}
