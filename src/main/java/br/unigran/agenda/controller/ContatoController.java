/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unigran.agenda.controller;

import br.unigran.agenda.form.ContatoForm;
import br.unigran.agenda.model.Contato;
import br.unigran.agenda.model.dao.ContatoImpl;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import lombok.Getter;

/**
 *
 * @author andre
 */
public class ContatoController {
     Contato contato;
    ContatoForm form;
    ContatoImpl dao;
     List<Contato> lista;
    public ContatoController(ContatoForm form) {
        dao = new ContatoImpl();
        this.form = form;
        contato=new Contato();
        atualizaTabela();
    }
  
    public List<Contato> listarTodos() {        
        return dao.findAll(contato);
    }

    public void atualizaTabela() {
         lista = listarTodos();
        String[] titulo = new String[]{"Tipo", "Descrição"};
        Object[][] data = new Object[lista.size()][titulo.length];
        for (int i = 0; i < lista.size(); i++) {
            data[i][0] = lista.get(i).getTipo();
            data[i][1] = lista.get(i).getDescricao();
            
        }        
        form.getJtListagem().setModel(new DefaultTableModel(data,
                titulo));
    }
}
