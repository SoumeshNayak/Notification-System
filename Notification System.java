
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

import java.util.ArrayList;
import java.util.List;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
abstract class INotification{
    abstract String getContent();
}
class SimpleNotification extends INotification{
    private String text;
    SimpleNotification(String text){
        this.text=text;
    }

    @Override
    String getContent() {
        return text;
    }
}
abstract class INotificationDecorator extends INotification{

}
class SignatureDecorator extends INotificationDecorator{
    private INotification notification;
    SignatureDecorator(INotification notification){
        this.notification=notification;
    }

    @Override
    String getContent() {
        return notification.getContent()+" SN_BOBA_KRI_ASHU";
    }
}
// INotification nd=new SignatureDecorator(new SimpleNotification("Hello"))
//nd.getContent();   then we will get the hello+signature
class TimeStampDecorator extends INotificationDecorator{
    private INotification notification;
    TimeStampDecorator(INotification notification){
        this.notification=notification;
    }

    @Override
    String getContent() {
        return notification.getContent()+"18/11/2025";
    }
}
abstract class IObservers{
    abstract  void updateObserver();
}
class Logging extends IObservers{
    private String name;
    NotificationObserbale obserbale;
    Logging(NotificationObserbale obserbale,String name){
        this.obserbale=obserbale;
        this.name=name;
    }
    @Override
    void updateObserver() {
        System.out.println("Hi "+ name +"You have a notification "+ obserbale.getNotificationContent());
    }
}
class NotificationEngine extends IObservers{
    IEngineStrategy es;
    NotificationObserbale obserbale;
    NotificationEngine(IEngineStrategy es,NotificationObserbale obserbale){
        this.es=es;
        this.obserbale=obserbale;
    }
    @Override
    void updateObserver() {
        es.sentNotification(obserbale.getNotificationContent());
    }
}

abstract class IObserbale{
    abstract void addObserver(IObservers ob);
    abstract void removeObserver(IObservers ob);
    abstract void notifyObservers();
}
class NotificationObserbale extends  IObserbale{
    List<IObservers> observers=new ArrayList<>();
    INotification notification;

    @Override
    void addObserver(IObservers ob) {
        observers.add(ob);
    }

    @Override
    void removeObserver(IObservers ob) {
        observers.remove(ob);
    }

    @Override
    void notifyObservers() {
        for(IObservers ob:observers){
            ob.updateObserver();
        }
    }
    public void setNotification(INotification notification){
        this.notification=notification;
    }
    public String getNotificationContent(){
        return notification.getContent();
    }
}
abstract class IEngineStrategy{
    abstract void sentNotification(String message);
}
class EmailStrategy extends  IEngineStrategy{
    private String email;
    EmailStrategy(String emial){
        this.email=emial;
    }

    @Override
    void sentNotification(String message) {
        System.out.println("Hi "+ email +" Here is the latest messages \n"+ message);
    }
}
class SMS extends  IEngineStrategy{
    private String phone;
    SMS(String phone){
        this.phone=phone;
    }

    @Override
    void sentNotification(String message) {
        System.out.println("Hi "+ phone +" Here is the latest messages \n"+ message);
    }
}
public class Main {
    public static void main(String[] args) {
        INotification nd=new SignatureDecorator(new SimpleNotification("Welcome to LLD cource"));
        NotificationObserbale observable1=new NotificationObserbale();
        observable1.setNotification(nd);

        IObservers observer1=new Logging(observable1,"Anku");
        IObservers observer2=new Logging(observable1,"Ajit");

        IObservers onserver3=new NotificationEngine(new EmailStrategy("soum2210@gmail.com"),observable1);

        observable1.addObserver(observer1);
        observable1.addObserver(observer2);
        observable1.addObserver(onserver3);


        observable1.notifyObservers();

    }
}
