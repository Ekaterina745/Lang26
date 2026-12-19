public class UseFinally {
    public static void genException(int what) {
        int t;
        int[] numbers = new int[2];
        System.out.println("получено: " +what);
        try {
            switch (what) {
                case 0:
                    t=10/what; //Генерация арифмитического исключения
                    break;
                case 1:
                    numbers[4] = 4; //Генерация исключения, связанного с выходом за границы массива
                    break;
                case 2:
                    return; //Выход из try без генерации исключения

            }
        }
        catch (ArithmeticException exc) {
            System.out.println("деление на ноль - недопустимая операция");
            return; //Выход из catch
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("ВЫход ха границы массива");
        }
        finally {
            System.out.println("Выход из try (блок finally)");
        }
    }
}
