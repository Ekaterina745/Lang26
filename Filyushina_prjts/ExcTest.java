public class ExcTest {
    static void genException() {
        int[] numbers = new int[4];
        System.out.println("Перед генерацией исключения");
        //Генерация исключений
        numbers[10] =11;
    }

}
