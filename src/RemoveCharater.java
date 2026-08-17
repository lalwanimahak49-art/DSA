public class RemoveCharater
{
    public static void main(String[] args) {

        String s = "apple banana mango";

        s = s.replace("a" , "");
        s = s.replace("b" , "");
        s = s.replace("m" , "");

        System.out.println(s);

    }
}
