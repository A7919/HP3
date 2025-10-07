//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача № 1
        var dog = 8.0;
        var cat =3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        //Задача № 2
        dog = dog + 4;
        cat = cat +4;
        paper = paper +4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        //Задача № 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper -7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        // Задача № 4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        //Задача № 5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog /3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        // Задача № 6
        var boxer1 = 78.2;
        System.out.println(boxer1 + " кг ");
        var boxer2 = 82.7 ;
        System.out.println(boxer2 + " кг " );
        var totalWeigt = boxer1 + boxer2;
        System.out.println("Общий вес обоих боксеров " +  totalWeigt + " кг ");
        var different = boxer2 - boxer1;
        System.out.println("Разница в весе между вторым и первым боксёром " + different + " кг ");
        //Задача № 7
        var remains = boxer2 % boxer1;
        System.out.println(" Остаток от деления между двумя весами составляет " + remains);
        //Задача № 8
        var totalTime = 640;
        System.out.println(totalTime + " часов ");
        var time = 8;
        System.out.println(time + " часов ");
        var person =  totalTime / time;
        System.out.println(" Всего работников в компании - " + person + " человек ");
        var totalPerson = person + 94;
        var finalTime = totalTime / totalPerson;
        System.out.println("Если в компании работает " + totalPerson + " человека, то всего " + finalTime + " часа работы может быть поделено между сотрудниками ");
    }

}

