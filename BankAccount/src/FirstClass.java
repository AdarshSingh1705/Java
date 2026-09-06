public class FirstClass {

    public static void main(String[] args) {
        String month = "December";
        System.out.println(
                switch (month) {
            case "January", "February", "March" -> {yield  "1st"; }
            case "April", "May", "June" -> {yield "2nd"; }
            case "July", "August", "September" -> "3rd";

            default -> {
                String badRequest = month + " is bad";
                yield badRequest;
            }
        });
    }
}
