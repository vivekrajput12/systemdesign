//We want to create different types of notifications:
//Email Notification
//SMS Notification
//Push Notification
//The client should not worry about which class to create or how to construct it.
//❌ Without Factory (Bad way — tightly coupled)
//class NotificationService {
//    public void sendNotification(String type) {
//        if(type.equals("EMAIL")) {
//            new EmailNotification().send();
//        } else if(type.equals("SMS")) {
//            new SmsNotification().send();
//        } else if(type.equals("PUSH")) {
//            new PushNotification().send();
//        }
//    }
//}


interface Notification {
    void send();
}

class NotificationFactory {

    public static Notification getNotification(String type) {
        if(type.equalsIgnoreCase("EMAIL")) {
            return new EmailNotification();
        } else if(type.equalsIgnoreCase("SMS")) {
            return new SmsNotification();
        } else if(type.equalsIgnoreCase("PUSH")) {
            return new PushNotification();
        }
        throw new IllegalArgumentException("Unknown notification type");
    }
}

class EmailNotification implements Notification {
    public void send() {
        System.out.println("Sending Email Notification");
    }
}

class SmsNotification implements Notification {
    public void send() {
        System.out.println("Sending SMS Notification");
    }
}

class PushNotification implements Notification {
    public void send() {
        System.out.println("Sending Push Notification");
    }
}

public class factoryDesignPattern {
    Notification notification = NotificationFactory.getNotification("SMS");
    notification.send();
}



//ABSTRACT DISIGN PATTERN IS NOTHNG BUT FACTORY OF FACTORY