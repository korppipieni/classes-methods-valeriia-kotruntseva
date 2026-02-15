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

  System.out.println();
  System.out.println("Задача 2");
  System.out.println();

  Person person1 = new Person();
  person1.fullName = "Петров В.В";
  person1.age = 30;

  Person person2 = new Person("Иванов А.А", 25);

  System.out.println("| Информация о людях |");
  System.out.println("Person 1: " + person1.fullName + ", возраст: " + person1.age);
  System.out.println("Person 2: " + person2.fullName + ", возраст: " + person2.age);

  System.out.println("\nДействия Петрова В.В");
  person1.move();
  person1.talk();


  System.out.println("\nДействия Иванова А.А");
  person2.move();
  person2.talk();

  System.out.println();
  System.out.println("Задача 3");
  System.out.println();

  Reader[] readers = new Reader[3];
  readers[0] = new Reader("Петров В.В.", "12345", "ФИТ", "15.05.1990", "+7-999-111-22-33");
  readers[1] = new Reader("Иванова А.А.", "12346", "Экономический", "20.08.1995", "+7-999-222-33-44");
  readers[2] = new Reader("Сидоров П.П.", "12347", "Юридический", "10.03.1992", "+7-999-333-44-55");

  System.out.println("| Информация о читателях |");
  for (Reader reader : readers) {
    reader.printInfo();
  }

  Book[] books = new Book[3];
  books[0] = new Book("Приключения", "Иванов И.И.");
  books[1] = new Book("Словарь", "Петров П.П.");
  books[2] = new Book("Энциклопедия", "Сидоров С.С.");

  String[] bookTitles = {"Приключения", "Словарь", "Энциклопедия"};

  System.out.println("\n| Действия Петрова В.В. |");
  Reader petrov = readers[0];

  System.out.println("\n| Метод takeBook |");
  petrov.takeBook(3);
  petrov.takeBook(bookTitles);
  petrov.takeBook(books);

  System.out.println("\n| Метод returnBook |");
  petrov.returnBook(3);
  petrov.returnBook(bookTitles);
  petrov.returnBook(books);

  System.out.println("\n| Действия Ивановой А.А. |");
  Reader ivanova = readers[1];
  ivanova.takeBook(2);
  String[] ivanovaBooks = {"Поэзия", "Роман"};
  ivanova.takeBook(ivanovaBooks);

  System.out.println("\n| Действия Сидорова П.П. |");
  Reader sidorov = readers[2];
  Book[] sidorovBooks = {new Book("Учебник", "Автор А.А."), new Book("Задачник", "Автор Б.Б.")};
  sidorov.takeBook(sidorovBooks);
  sidorov.returnBook(sidorovBooks);
}


