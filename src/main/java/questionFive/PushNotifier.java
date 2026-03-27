package questionFive;

public class PushNotifier implements Notifier {
    public void notifyUser(String message){
        System.out.println("Sending PUSH: " + message);
    }
}
