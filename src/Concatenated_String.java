public class Concatenated_String {
    public static void main(String[] args) {
        int a = 5;
        String text = "13" + a;
        System.out.println(text);

        String firstName = "Martin";
        String lastName = "Edward";
        String fullName = lastName + " " + firstName;
        String anotherFullName = lastName.concat(" ").concat(firstName);
        System.out.println(fullName);
        System.out.println(anotherFullName);
        System.out.println(12 + 'a');
    }
}
