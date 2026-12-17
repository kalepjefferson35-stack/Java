class staticMember {

    static String collegeName = "HICET";

    public static void main(String[] args) {

        staticMember s1 = new staticMember();
        staticMember s2 = new staticMember();

        System.out.println(s1.collegeName);
        System.out.println(s2.collegeName);
    }
}
