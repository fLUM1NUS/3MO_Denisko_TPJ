import static java.lang.Math.pow;
import static java.lang.Math.round;

void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("\n1 для расчёта суммы\n2 для расчёта процента");
    int choice = sc.nextInt();
    switch (choice) {
        case 1: System.out.println("Введите 'начальную сумму', 'процент', 'период' через пробел"); break;
        case 2: System.out.println("Введите 'начальную сумму', 'конечную сумму', 'период' через пробел"); break;
        default:
            System.out.println("Invalid choice"); return;
    }
    sc.nextLine();
    double a=0,b=0,c=0;
    try {
        String in =  sc.nextLine();
        String[] inp =  in.replace(',','.').split(" ");
        a = Double.parseDouble(inp[0]);
        b = Double.parseDouble(inp[1]);
        c = Double.parseDouble(inp[2]);
    } catch (Exception e) {
        System.out.println("Invalid number");
        return;
    }
    switch (choice) {
        case 1: System.out.println( round(a * pow((1+(b/100)), c)) ); break;
        case 2: System.out.println( round((pow(a/b, 1/c) -1)*100) ); break;
    }
}
