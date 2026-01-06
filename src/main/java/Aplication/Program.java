package Aplication;

import Domain.Pessoa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Program {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa(null,"Carlos", "carlos@gmail.com");
        Pessoa p2 = new Pessoa(null,"Joao", "joao@gmail.com");
        Pessoa p3 = new Pessoa(null,"Maria", "maria@gmail.com");

        //CRIAÇAO DO ENTITY FACTURE PARA PEGANDO OS DADOS DO POM.XML;
        //CRIAÇAO DO MANAGER ATRAVEZ DO FACTORY;

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();
        //OPERAÇOES SEM SER DE CONSULTA PRESISAM DA OPERAÇÃO BEGIN/COMMIT;
        em.getTransaction().begin();

        //jogando os objetos do banco de dados
        //em.persist(p1);
        //em.persist(p2);
        //em.persist(p3);

        //ACHAR um objeto no banco
        Pessoa p = em.find(Pessoa.class,2 );
        System.out.println(p);

        //REMOVER uma pessoa do banco
        em.remove(p);


        em.getTransaction().commit();

        System.out.println("FEITO!!");
        em.close();
        emf.close();

    }
}
