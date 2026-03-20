/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unigran.agenda.model.dao;

import br.unigran.agenda.model.Pessoa;
import java.util.List;

/**
 *
 * @author andre
 */
public interface PessoaDao{
    public List<Pessoa> findPessoabyIdade(int idade);
    public List<Pessoa> findPessoabyAniversario();
    public Pessoa findPessoabyEmail(String email);
    
}
