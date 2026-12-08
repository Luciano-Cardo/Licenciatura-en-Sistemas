package ar.edu.unlp.info.oo1.ejercicio14;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JobSchedulerTest {
    private JobDescription job1;
    private JobDescription job2;

    @BeforeEach
    public void setUp() {
        job1 = new JobDescription(10.0, 1, "Trabajo de menor prioridad");
        job2 = new JobDescription(5.0, 5, "Trabajo de mayor prioridad");
    }

    @Test
    public void testFIFO() {
        JobScheduler scheduler = new FIFOJobScheduler();
        scheduler.schedule(job1);
        scheduler.schedule(job2);
        assertEquals(job1, scheduler.next());
        assertEquals(1, scheduler.getJobs().size());
    }

    @Test
    public void testHighestPriority() {
        JobScheduler scheduler = new HighestPriorityJobScheduler();
        scheduler.schedule(job1);
        scheduler.schedule(job2);
        assertEquals(job2, scheduler.next());
        assertEquals(1, scheduler.getJobs().size());
    }
}
