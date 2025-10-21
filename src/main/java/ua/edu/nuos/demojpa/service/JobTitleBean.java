package ua.edu.nuos.demojpa.service;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import ua.edu.nuos.demojpa.dao.JobTitleDao;
import ua.edu.nuos.demojpa.data.JobTitle;

import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class JobTitleBean implements Serializable {

    @EJB
    private JobTitleDao jobTitleDao;

    private JobTitle jobTitle = new JobTitle();

    public List<JobTitle> getJobTitles() {
        return jobTitleDao.findAll();
    }

    public JobTitle getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(JobTitle jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void add() {
        jobTitleDao.save(jobTitle);
        jobTitle = new JobTitle();
    }
}
