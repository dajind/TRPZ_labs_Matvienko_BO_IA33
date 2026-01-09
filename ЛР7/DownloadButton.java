package ЛР7;

public class DownloadButton extends DownloadComponent {
    private String state = "Start"; // Початковий стан

    public DownloadButton(DownloadMediator mediator, String name) {
        super(mediator, name);
    }

    // Дія: користувач натиснув кнопку
    public void click() {
        if (state.equals("Start")) {
            System.out.println(name + " натиснута. Спроба розпочати завантаження.");
            // Сповіщаємо Посередника
            mediator.notify(this, "START_CLICKED");
        } else if (state.equals("Pause")) {
            System.out.println(name + " натиснута. Спроба призупинити завантаження.");
            // Сповіщаємо Посередника
            mediator.notify(this, "PAUSE_CLICKED");
        }
    }

    // Реакція: отримуємо команди від Посередника для зміни власного стану
    @Override
    public void receive(String message) {
        if (message.equals("SET_PAUSE")) {
            this.state = "Pause";
            System.out.println(name + ": Статус змінено на 'Пауза'");
        } else if (message.equals("SET_START")) {
            this.state = "Start";
            System.out.println(name + ": Статус змінено на 'Старт'");
        }
    }
}