public class PassByRefference {
    public static void main(String[] args) {
        Data x = new Data();
        x.number = 1000;
        addNumber(x);
        IO.println("x = " + x.number);
    }

    public static void addNumber(Data data) {
        data.number++;
    }
}