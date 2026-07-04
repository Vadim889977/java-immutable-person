public class Main {
    public static void main(String[] args) {

        Address address = new Address("Пермь");
        Person person = new Person("Вадим", address);

        address.setCity("Сочи");

        System.out.println(person.getAddress().getCity());


    
    }
}