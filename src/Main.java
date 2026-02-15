//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

  Phone phone1 = new Phone("+7-111-123-45-67", "Iphone 14", 175.0);
  Phone phone2 = new Phone("+7-222-123-45-67", "Samsung");
  Phone phone3 = new Phone();

  phone3.number = "+7-333-123-45-67";
  phone3.model = "Sony Ericsson";
  phone3.weight = 180.5;

  System.out.println("| Информация о телефонах |");
  System.out.println("Телефон 1: " + phone1.number + ", " + phone1.model + ", " + phone1.weight + "g");
  System.out.println("Телефон 2: " + phone2.number + ", " + phone2.model + ", " + phone2.weight + "g");
  System.out.println("Телефон 3: " + phone3.number + ", " + phone3.model + ", " + phone3.weight + "g");

  System.out.println("\n| Звонки |");
  phone1.receiveCall("Анна");
  System.out.println("Номер: " + phone1.getNumber());

  phone2.receiveCall("Василий");
  System.out.println("Номер: " + phone2.getNumber());

  phone3.receiveCall("Мария");
  System.out.println("Номер: " + phone3.getNumber());

  System.out.println("\n | Звонки (с номером звонящего) |");
  phone1.receiveCall("Алексей", "+7-111-222-33-44");
  phone2.receiveCall("Петр", "+7-222-333-44-55");
  phone3.receiveCall("Иван", "+7-333-444-55-66");

  System.out.println("\n| Отправка сообщений |");
  phone1.sendMessage("+7-812-111-22-33", "+7-812-222-33-44", "+7-812-333-44-55");
  System.out.println("\n| Номера телефонов объектов |");
  System.out.println("Номер phone1: " + phone1.getNumber());
  System.out.println("Номер phone2: " + phone2.getNumber());
  System.out.println("Номер phone3: " + phone3.getNumber());
}
