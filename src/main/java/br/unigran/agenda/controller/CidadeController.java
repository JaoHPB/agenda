/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unigran.agenda.controller;

import br.unigran.agenda.form.CidadeForm;
import br.unigran.agenda.model.Cidade;
import br.unigran.agenda.model.dao.CidadeImpl;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author andre
 */
public class CidadeController {

    Cidade cidade;
    CidadeForm form;
    CidadeImpl dao;
    List<Cidade> lista;

    public CidadeController(CidadeForm form, Cidade c) {
        dao = new CidadeImpl();
        this.cidade = c;
        this.form = form;
        if (cidade == null) {
            cidade = new Cidade();
        }

        form.salvar(e -> salvar());
        atualizaTabela();
    }

    public void salvar() {
        try {
            cidade.setNome(form.getTxtNome().getText());
            dao.salvarOuAtualiza(cidade);
            cidade = new Cidade();
            form.limparCampos();
        } catch (Exception e) {
        } finally {
            atualizaTabela();
        }
    }

    public List<Cidade> listarTodos() {
        return dao.findAll(cidade);
    }

    public void atualizaTabela() {
        lista = listarTodos();
        String[] titulo = new String[]{"Codigo", "Nome"};
        Object[][] data = new Object[lista.size()][titulo.length];
        for (int i = 0; i < lista.size(); i++) {
            data[i][0] = lista.get(i).getId();
            data[i][1] = lista.get(i).getNome();

        }
        form.getJtListagem().setModel(new DefaultTableModel(data,
                titulo));
    }
}
