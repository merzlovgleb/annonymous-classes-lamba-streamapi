// класс, который содержит в себе что-то что умеет бегать (объект класса, который реализует интерфейс Runnable)
public class RunnableHolder {
    private Runnable runnable;

    public RunnableHolder(Runnable runnable) {
        this.runnable = runnable;
    }

    public void run() {
        runnable.run();
    }
}


