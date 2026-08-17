public class RemoveAllCharactersOtherThanAlphabets
{
    public static void main(String[] args) {

        String str = "MahakLalwani141@#$%&*";

        str = str.replaceAll("[^a-zA-Z]", "");

        System.out.println(str);
    }
}
