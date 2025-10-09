public class Main {
    public static void main(String[] args) {
//Task1
        byte byteType = 14;
        System.out.println("Значение переменной byteType с типом byte равно " + byteType);
        short shortType = 27027;
        System.out.println("Значение переменной shortType с типом short равно " + shortType);
        int intType = 1567423;
        System.out.println("Значение переменной intType с типом int равно " + intType);
        long longType = 785986123L;
        System.out.println("Значение переменной longType с типом long равно " + longType);
        float floatType = 16.61f;
        System.out.println("Значение переменной floatType с типом float равно " + floatType);
        double doubleType = 3.141592653589;
        System.out.println("Значение переменной doubleType с типом double равно " + doubleType);
//Task2
        float a = 27.12f;
        long b = 987678965549L;
        float c = 2.786f;
        short d = 569;
        short e = -159;
        short f = 27897;
        byte g = 67;
//Task3
        byte classLP = 23;
        byte classAS = 27;
        byte classEA = 30;
        short paper = 480;
        short eachStudentPaper = (short) (paper/ (classLP + classAS + classEA));
        System.out.println("На каждого ученика рассчитано " + eachStudentPaper + " листов бумаги");
//Task4
        byte bottles = 16;
        byte minutes = 2;
        byte performancePerMinute = (byte) (bottles/ minutes);
        short time20Minutes = (short) (performancePerMinute * 20);
        System.out.println("За 20 минут машина произвела " + time20Minutes + " штук бутылок");
        short time1Day = (short) (performancePerMinute * 60 * 24);
        System.out.println("За сутки машина произвела " + time1Day + " штук бутылок");
        int time3Days = time1Day * 3;
        System.out.println("За 3 суток машина произвела " + time3Days + " штук бутылок");
        int time1Month  = time1Day * 30;
        System.out.println("За месяц машина произвела " + time1Month + " штук бутылок");
//Task5
        byte cansOfPaint = 120;
        byte whitePaintPerClass = 2;
        byte brownPaintPerClass = 4;
        byte classes = (byte) (cansOfPaint/ (whitePaintPerClass + brownPaintPerClass));
        byte cansWhitePaint = (byte) (whitePaintPerClass * classes);
        byte cansBrownPaint = (byte) (brownPaintPerClass * classes);
        System.out.println("В школе, где " + classes + " классов, нужно " + cansWhitePaint + " банок белой краски и " + cansBrownPaint + " банок коричневой краски");
//Task6
        byte oneBanana = 80;
        byte bananas = 5;
        byte milk = 105;
        byte milkPortions = 2;
        byte iceCream = 100;
        byte iceCreamPortion = 2;
        byte oneEgg = 70;
        byte eggs = 4;
        int breakfast = (oneBanana * bananas) + (milk * milkPortions) + (iceCream * iceCreamPortion) + (oneEgg * eggs);
        System.out.println("Вес такого завтрака " + breakfast + " грамм");
        int grPerKg = 1000;
        float breakfastKg = (float) breakfast / grPerKg;
        System.out.println("Вес такого завтрака " + breakfastKg + " килограмм");
//Task7
        byte totalLoseWeight = 7;
        short oneLoseWeight = 250;
        short secondLoseWeight = 500;
        short averageLoseWeight = (short) ((oneLoseWeight + secondLoseWeight)/ 2);
        short grPerKilo = 1000;
        short days1 = (short) ((totalLoseWeight * grPerKilo)/ oneLoseWeight);
        System.out.println(days1 + " дней уйдет на похудение, если спортсмен будет сбрасывать " + oneLoseWeight + " грамм в день");
        short days2 = (short) ((totalLoseWeight * grPerKilo)/ secondLoseWeight);
        System.out.println(days2 + " дней уйдет на похудение, если спортсмен будет сбрасывать " + secondLoseWeight + " грамм в день");
        short daysAverage = (short) ((totalLoseWeight * grPerKilo)/ averageLoseWeight);
        System.out.println(daysAverage + " дней уйдет на похудение, если спортсмен будет сбрасывать " + averageLoseWeight + " грамм в день");
//Task8
        int salaryMasha = 67760;
        int salaryDenis = 83690;
        int salaryKristina = 76230;
        int newSalaryMasha = (int) (salaryMasha * 1.1);
        int salaryDifferenceMasha = (newSalaryMasha - salaryMasha) * 12;
        System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + salaryDifferenceMasha + " рублей");
        int newSalaryDenis = (int) (salaryDenis * 1.1);
        int salaryDifferenceDenis = (newSalaryDenis - salaryDenis) * 12;
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + salaryDifferenceDenis + " рублей");
        int newSalaryKristina = (int) (salaryKristina * 1.1);
        int salaryDifferenceKristina = (newSalaryKristina - salaryKristina) * 12;
        System.out.println("Кристина теперь получает " + newSalaryKristina + " рублей. Годовой доход вырос на " + salaryDifferenceKristina + " рублей");

    }
}