void main() {
    while (true) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        if (input.equals("exit")) {break;}
        String[] m =  input.split(" ");
        String command = m[1];
        double r = 0;
        switch (command) {
            case "*": r = Double.parseDouble(m[0]) * Double.parseDouble(m[2]); break;
            case "/": r = Double.parseDouble(m[0]) / Double.parseDouble(m[2]); break;
            case "+": r = Double.parseDouble(m[0]) + Double.parseDouble(m[2]); break;
            case "-": r = Double.parseDouble(m[0]) - Double.parseDouble(m[2]); break;
            default: {
                System.out.println("Invalid input");
                continue;
            }
        }
        System.out.println(r + "");
    }
}
