class staticMethod {

    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int result = staticMethod.add(10, 20);

        System.out.println("Sum = " + result);
    }
}
