package ar.edu.unlp.info.oo1.ejercicio14;

public class FIFOJobScheduler extends JobScheduler {

    public FIFOJobScheduler() {
        super();
    }

    @Override
    protected JobDescription nextJob() {
        JobDescription siguiente = null;
        if (!this.jobs.isEmpty()) {
            siguiente = this.jobs.get(0);
        }
        return siguiente;
    }
}