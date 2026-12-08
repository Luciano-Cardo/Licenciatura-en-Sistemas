package ar.edu.unlp.info.oo1.ejercicio14;

public class LIFOJobScheduler extends JobScheduler {

    public LIFOJobScheduler() {
        super();
    }

    @Override
    protected JobDescription nextJob() {
        JobDescription siguiente = null;
        if (!this.jobs.isEmpty()) {
            siguiente = this.jobs.get(this.jobs.size() - 1);
        }
        return siguiente;
    }
}