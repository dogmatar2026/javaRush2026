package level25.task06;

public class EmailClient {
    // Нестатический внутренний класс: письмо существует только в контексте EmailClient


    // Метод, который "составляет" письмо и возвращает новый объект Email
    public Email composeEmail(String messageContent) {
        return new Email(messageContent);
        // Создаем письмо, привязанное к текущему экземпляру EmailClient

    }


    public class Email {
        private String content;

        public Email(String content) {
            this.content = content;
        }

        public String getContent() {
            return content;
        }
    }
}
