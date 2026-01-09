package ЛР7;

public abstract class DownloadComponent {
    protected DownloadMediator mediator;
    protected String name;

    public DownloadComponent(DownloadMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    // Метод, який використовується для отримання команд від Посередника
    public abstract void receive(String message);
}