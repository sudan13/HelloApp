public class helloapp {
    public static void main(String[] args) {

        String greeting;

        if (args.length == 0) {
            greeting = "Hello, World!";
        } else {
            StringBuilder names = new StringBuilder();

            for (String name : args) {
                if (names.length() > 0) {
                    names.append(", ");
                }
                names.append(name);
            }

            greeting = "Hello, " + names + "!";
        }

        System.out.println(greeting);
    }
}