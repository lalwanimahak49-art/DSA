public class StringEquals
{
    public static void main(String[] args) {

        String str = "Hello Java";
        String str2 = "Hello World";
        String str3 = str;

        if (str.equals(str2)) {
            System.out.println("String is equal");


        } else if (str == str3) {
            System.out.println("String addreess is equal");


        } else{
            System.out.println("Strings are not equal");
        }
    }
}
