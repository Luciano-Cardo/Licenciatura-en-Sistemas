package ar.edu.unlp.info.oo1.ejercicio14;

public class HighestPriorityJobScheduler extends JobScheduler {

    public HighestPriorityJobScheduler() {
        super();
    }

    @Override
    protected JobDescription nextJob() {
        JobDescription siguiente = null;
        if (!this.jobs.isEmpty()) {
            siguiente = this.jobs.stream()
                .max((j1, j2) -> Integer.compare(j1.getPriority(), j2.getPriority()))
                .orElse(null);
        }
        return siguiente;
    }
}