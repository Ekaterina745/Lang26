package com.company;

//Генерация исключения внутри метода genException() класса ExcMeth, а перехват происходит в методе main() класса class Main
class ExcMeth {
    static void genException() {
        int[] nums = new int[4];
        System.out.println("Перед генирацией исключения");
        nums[9] = 10;
        System.out.println("Не отображаеться при возникновении исключения");
    }
}
public class pr004 {

    public static void main(String[] args) {
        try {
            ExcMeth.genException();
            System.out.println("Не отображаеться при возникновении исключения");
        } catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Индекс за пределами массива");

        }
        System.out.println("Выполняется после оператора catch");
    }
}
