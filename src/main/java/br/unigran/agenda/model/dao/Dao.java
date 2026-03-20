package br.unigran.agenda.model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public abstract class Dao {
    EntityManagerFactory emf=Persistence.createEntityManagerFactory("br.unigran_Agenda_jar_1.0-SNAPSHOTPU");
    EntityManager em=emf.createEntityManager();
    EntityTransaction etx=em.getTransaction();

    public Dao() {
//    emf= Persistence.createEntityManagerFactory("");
//    em=emf.createEntityManager();
//    etx=em.getTransaction();
    }
    public void salvar(Object o){
        try{
            etx.begin();
            em.persist(o);
            etx.commit();//opcional --por padrão ao commit  
        }catch(Exception e){
           etx.rollback();
        }finally{
            em.close();
        }
        
    }
    public void salvarOuAtualiza(Object o){
        etx.begin();
        em.merge(o);
        etx.commit();//opcional --por padrão ao commit  
    }
    public void remove(Object o){
        etx.begin();
        em.remove(o);
        etx.commit();//opcional --por padrão ao commit  
    }
   
    public <T>T findTemplate(T o){
        return (T) em.find(o.getClass(),o);
        
    }
    public Object findObject(Object o){
        return em.find(o.getClass(),o);
    }
    
    //"select c.nome,c.idade from Cliente c"
    public <T> List<T> findAll(T o){
        return em.createQuery("select o from "
                +o.getClass().getSimpleName()+" o").getResultList();
    }
    public List findAllNativo(Class c){
        return em.createNativeQuery("select * from "+c.getSimpleName(),c)
                .getResultList();
    }
   
}
