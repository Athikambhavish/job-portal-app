package com.mahmudalam.jobportal.spring_boot_job_portal_app.interfaces;

import com.mahmudalam.jobportal.spring_boot_job_portal_app.model.JobPostModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

@Component
public class SearchRepoImplements implements SearchRepository {

    @Autowired
    private EntityManager entityManager;

    @Override
    public List<JobPostModel> findByText(String text) {
        String likeParam = "%" + text.toLowerCase() + "%";
        String jpql = "SELECT j FROM JobPostModel j WHERE " +
                      "LOWER(j.profile) LIKE :text OR " +
                      "LOWER(j.desc) LIKE :text OR " +
                      "LOWER(j.techsRaw) LIKE :text " +
                      "ORDER BY j.exp DESC";
        TypedQuery<JobPostModel> query =
                entityManager.createQuery(jpql, JobPostModel.class);
        query.setParameter("text", likeParam);
        return query.getResultList();
    }
}
