public class StopWatch {
    private long startTime;
    private long endTime;
    private boolean running;

    public StopWatch() {
        this.startTime = 0;
        this.endTime = 0;
        this.running = false;
    }

    public void start() {
        this.startTime = System.currentTimeMillis();
        this.running = true;
    }

    public void stop() {
        this.endTime = System.currentTimeMillis();
        this.running = false;
    }

    public long getElapsedTime() {
        if (running) {
            return System.currentTimeMillis() - startTime;
        }
        return endTime - startTime;
    }
}