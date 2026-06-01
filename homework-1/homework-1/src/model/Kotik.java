package model;

public class Kotik {

    private String name;
    private int weight;


    private int levelSatiety = 10;

    private static int countCat = 0;

    private String meow1 = "Мяу";
    private String meow2 = "Мяяяяу";


    public Kotik() {
        countCat += 1;

    }

    public Kotik(String name, int weight) {
        this.name = name;
        this.weight = weight;
        countCat += 1;
    }

    // Геттеры и сеттеры

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public static int getCountCat() {
        System.out.println("Всего создано котов:");
        return countCat;
    }

    // Основные методы
//1
    public void play() {
        if (levelSatiety > 0) {
            System.out.println("Играю");
            levelSatiety -= 1;
        } else System.out.println("Накорми меня, я голоден");
    }

    //2
    public void sleep() {
        if (levelSatiety > 0) {
            System.out.println("Сплю");
            levelSatiety -= 1;
        } else System.out.println("Накорми меня, я голоден");
    }

    //3
    public void chaseMouse() {
        if (levelSatiety > 0) {
            System.out.println("Ловлю мышей");
            levelSatiety -= 1;
        } else System.out.println("Накорми меня, я голоден");
    }

    //4
    public void run() {
        if (levelSatiety > 0) {
            System.out.println("Бегаю");
            levelSatiety -= 1;
        } else System.out.println("Накорми меня, я голоден");
    }

    //5
    public void jump() {
        if (levelSatiety > 0) {
            System.out.println("Прыгаю");
            levelSatiety -= 1;
        } else System.out.println("Накорми меня, я голоден");
    }

    public String say1() {
        System.out.println(meow1);

        return meow1;
    }

    public String say2() {
        System.out.println(meow2);

        return meow2;
    }
    // Перегрузка методов

    public void eat(int countEat) {
        levelSatiety += countEat;
    }

    public void eat(int countEat, String nameFood) {
        levelSatiety += countEat;
        System.out.println("Я кушаю $nameFood");
    }

    public void eat() {
        eat(10, "Форель");
    }


    public void liveAnotherDay() {
        for (int i = 0; i <= 24; i++) {
            int randomAction = (int) (Math.random() * 5) + 1;
            ;
            switch (randomAction) {
                case 1 -> play();
                case 2 -> sleep();
                case 3 -> chaseMouse();
                case 4 -> run();
                case 5 -> jump();

            }
        }
    }


}


