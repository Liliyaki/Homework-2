//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var dog = 8.0;
        var cat =3.6;
        var paper = 763789;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);
        dog = dog + 4;
        cat = cat + 4;
        paper = paper +4;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println("dog = " + dog + " cat = " + cat + " paper = " + paper);

        var friend = 19;
        System.out.println("friend = " + friend);
        friend = friend + 2;
        System.out.println("friend =  " + friend);
        friend = friend / 7;
        System.out.println("friend = " + friend);

        var frog = 3.5;
        frog = frog * 10;
        System.out.println("frog = " + frog);
        frog = frog /3.5;
        System.out.println("frog = " + frog);
        frog = frog +4;
        System.out.println("frog = " + frog);

        var firstBox = 78.2;
        var secondBox = 82.7;
        var totalMass = firstBox + secondBox;
        System.out.println("Общая масса двух бойцов " + totalMass + " кг");
        var massDifference = secondBox - firstBox;
        System.out.println("Разница между массами бойцов равна " + massDifference + " кг");
        var remains = secondBox % firstBox;
        System.out.println("Остаток от деления между двумя весами равна " + remains + " кг");

        var totalHours = 640;
        var workingDay = 8;
        var numberOfStuff = totalHours / workingDay;
        System.out.println("Всего работников в компании - " + numberOfStuff + " человек.");
        numberOfStuff = numberOfStuff + 94;
        totalHours = workingDay * numberOfStuff;
        System.out.println("Если в колмпании работает " + numberOfStuff + " человек, то всего " + totalHours + " часов работы может быть поделено между  сотрудниками.");
    }
}