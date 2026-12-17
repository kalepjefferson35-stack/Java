class staticMember {

    static String collegeName = "HICET";

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println(s1.collegeName);
        System.out.println(s2.collegeName);
    }
}