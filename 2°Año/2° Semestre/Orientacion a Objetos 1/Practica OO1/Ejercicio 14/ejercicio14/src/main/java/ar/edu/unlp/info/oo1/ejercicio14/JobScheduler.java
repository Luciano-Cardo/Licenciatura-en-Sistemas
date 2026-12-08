package ar.edu.unlp.info.oo1.ejercicio14;

import java.util.ArrayList;
import java.util.List;

public abstract class JobScheduler {
    protected List<JobDescription> jobs;

    public JobScheduler() {
        this.jobs = new ArrayList<>();
    }

    public void schedule(JobDescription job) {
        this.jobs.add(job);
    }

    public void unschedule(JobDescription job) {
        this.jobs.remove(job);
    }

    public List<JobDescription> getJobs() {
        return this.jobs;
    }

    public JobDescription next() {
        JobDescription job = this.nextJob();
        this.unschedule(job);
        return job;
    }

    protected abstract JobDescription nextJob();
}