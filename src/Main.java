public class Main {
    public static void main(String[] args) {
        Builder builder = new Builder();
        builder.setLastName("colella");
        builder.setFirstName("sabrina");
        builder.setAddress("via caganzzi 2");
        builder.setAge(20);
        Person persona1 = builder.build();
        builder.setLastName("rossi");
        builder.setFirstName("mario");
        builder.setAddress("via maldive 3");
        builder.setAge(18);
        Person persona2 = builder.build();
        System.out.println(persona1);
        System.out.println(persona2);


    }
}