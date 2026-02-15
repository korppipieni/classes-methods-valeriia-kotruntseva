public class Phone{
    String number;
    String model;
    Double weight;

    public Phone (String number, String model, double weight){
        this.number = number;
        this.model = model;
        this.weight = weight;
    }
    public Phone (String number, String model){
        this.number = number;
        this.model = model;
    }

    public Phone() {
    }

    public void receiveCall(String name){
        System.out.println("Звонит " + name);
    }
    public void receiveCall(String name, String callerNumber){
        System.out.println("Звонит " + name + " с номера " + callerNumber);
    }
    public String getNumber(){
        return number;
    }

    public void sendMessage(String... phoneNumbers){
        System.out.println("Сообщение будет отправлено на следующие номера:" );
        for (String phoneNumber : phoneNumbers){
            System.out.println("- " + phoneNumber);
        }
    }
}
