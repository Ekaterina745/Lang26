package com.company;
//Возникновение и перехват исключения ArrayIndexOutOfBoundsException
public class pr003 {
    public class Main {
        public static void main(String[] args) {
            int[] nums = new int[4];
            try {
                System.out.println("Перед генирацией исключения");
                //Генерируем исключения, связанное с выходом за границы массива
                nums[2] = 10;
                System.out.println("Не отображаеться при возникновении исключения");
            }
            catch (ArrayIndexOutOfBoundsException exc) {
                //Перехват исключения
                System.out.println("Индекс за пределами массива");

            }
            System.out.println("Выполняется после оператора catch");
        }
    }

}
