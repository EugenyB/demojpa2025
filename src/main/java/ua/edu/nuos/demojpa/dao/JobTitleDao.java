package ua.edu.nuos.demojpa.dao;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ua.edu.nuos.demojpa.data.JobTitle;

import java.util.List;

@Stateless
public class JobTitleDao {

    @PersistenceContext
    private EntityManager em;

    public void save(JobTitle entity) {
        em.persist(entity);
    }

    public List<JobTitle> findAll() {
        return em.createQuery("SELECT j FROM JobTitle j", JobTitle.class).getResultList();
    }
}
