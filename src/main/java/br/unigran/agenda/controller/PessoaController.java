package br.unigran.agenda.controller;

import br.unigran.agenda.form.PessoaForm;
import br.unigran.agenda.model.Contato;
import br.unigran.agenda.model.Pessoa;
import br.unigran.agenda.model.dao.PessoaImpl;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class PessoaController {
      Pessoa pessoa;
    PessoaForm form;
    PessoaImpl dao;
     List<Pessoa> lista;
    public PessoaController(PessoaForm form, Pessoa c) {
       dao= new PessoaImpl();
        this.form = form;
        this.pessoa = c;
      
        if (pessoa == null) 
            pessoa = new Pessoa();
        
        form.salvar(e -> salvar());
        atualizaTabelaContatos();
    }
    
    public void salvar() {        
        if (pessoa == null) {
            pessoa = new Pessoa();
        }
        pessoa.setNome(form.getTxtNome().getText());
        dao.salvar(pessoa);
        pessoa = new Pessoa();
        limparCampos();
    }

    public List<Pessoa> listarTodos() {        
        return dao.findAll(pessoa);
    }

    public void atualizaTabelaContatos() {
         List<Contato> l = pessoa.getContatos();
        String[] titulo = new String[]{"tipo", "Descrição"};
        Object[][] data = new Object[l.size()][titulo.length];
        for (int i = 0; i < l.size(); i++) {
            data[i][0] = l.get(i).getTipo();
            data[i][1] = l.get(i).getDescricao();
            
        }        
        form.getJtContatos().setModel(new DefaultTableModel(data,
                titulo));
    }

    private void limparCampos() {

    }
}
