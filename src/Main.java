void main() {
    System.out.println("Введите год");
    int y = 0;
    try (Scanner sc = new Scanner(System.in);) {
        y = sc.nextInt();
        if (y <= 0) throw new InputMismatchException();
    }
    catch (InputMismatchException e) {
        System.out.println("Не верный формат. Год - положительное ненулевое число");
        return;
    }
    System.out.println(y + " год" + ((Year.isLeap(y)) ? "" : " не") + " високосный" );
}
