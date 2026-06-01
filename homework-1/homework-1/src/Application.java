import model.Kotik;

public class Application {

    public static void main(String[] args) {
        Kotik kot1 = new Kotik("Борис", 5);

        Kotik kot2 = new Kotik();
        kot2.setName("Степан");
        kot2.setWeight(6);

        Kotik kot3 = new Kotik();

        System.out.println(kot1.getName());
        System.out.println((kot1.getWeight()));
        kot1.eat(51);
        kot1.liveAnotherDay();
        String res1 = kot1.say1();


        System.out.println(kot2.getName());
        System.out.println(kot2.getWeight());
        kot2.eat();
        kot2.liveAnotherDay();
        String res2 = kot2.say2();



        if (res1.equalsIgnoreCase(res2)) {
            System.out.println("Коты мяукают одинаково");
        } else System.out.println("Коты мяукают по-разному");

        System.out.println(Kotik.getCountCat());
    }
}