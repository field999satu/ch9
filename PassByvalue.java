public class PassByvalue {

    public static void main(String[] args) {

        Data x = new Data(); // สร้าง object
        x.number = 1000;
        addNumber(x);
        System.out.println("x = " + x.number);
    }

    public static void addNumber(Data data) {
        data.number++;
    }
}