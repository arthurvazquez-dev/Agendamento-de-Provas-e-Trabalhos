package com.pap.dao;

import java.util.List;

import com.pap.entity.Agendamento;
import com.pap.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class AgendamentoDao {

    public void salvarOuAtualizar(Agendamento agendamento) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();

            if (agendamento.getId() == null) {
                em.persist(agendamento);
            } else {
                em.merge(agendamento);
            }

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void excluir(Agendamento agendamento) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();

            Agendamento agendamentoEncontrado = em.find(Agendamento.class, agendamento.getId());
            if (agendamentoEncontrado != null) {
                em.remove(agendamentoEncontrado);
            }

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Agendamento> listar() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Agendamento> query = em.createQuery(
                    "SELECT a FROM Agendamento a ORDER BY a.dataHora", Agendamento.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
