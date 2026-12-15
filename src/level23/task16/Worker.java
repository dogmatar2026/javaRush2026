package level23.task16;

public abstract class Worker {
    private String employeeName;
    public abstract void work();

    public Worker(String employeeName) {
        this.employeeName = employeeName;
    }
}
