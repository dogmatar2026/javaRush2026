package level25.task06;

public class Main {
    public static void main(String[] args) {
        EmailClient client = new EmailClient();
        System.out.println(client.composeEmail("Письмо").getContent());


    }
}
