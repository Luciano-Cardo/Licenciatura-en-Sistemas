package ar.edu.unlp.info.oo1.ejercicio14;

import java.util.List;

public interface JobSchedulerStrategy {
    JobDescription next(List<JobDescription> jobs);
}