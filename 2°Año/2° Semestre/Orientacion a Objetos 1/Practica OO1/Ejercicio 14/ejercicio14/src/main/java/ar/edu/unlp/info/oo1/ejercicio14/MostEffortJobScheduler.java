package ar.edu.unlp.info.oo1.ejercicio14;

public class MostEffortJobScheduler extends JobScheduler {

    public MostEffortJobScheduler() {
        super();
    }

    @Override
    protected JobDescription nextJob() {
        JobDescription siguiente = null;
        if (!this.jobs.isEmpty()) {
            siguiente = this.jobs.stream()
                .max((j1, j2) -> Double.compare(j1.getEffort(), j2.getEffort()))
                .orElse(null);
        }
        return siguiente;
    }
}