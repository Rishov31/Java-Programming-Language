public class StaticKeyword {
    public static void main(String args[]) {
    // For static variable Student class ka koibhi object banalo agar vo object schl name ko declare kar deta 
    // haan too vo baki saare object ke liye vhi declare ho jayega.
     Student s1 = new Student();
     s1.schoolName = "JMV";

     Student s2 = new Student();
     System.out.println(s2.schoolName); // Then it will return JMV .
    
    Student s3 = new Student();
    s3.schoolName = "ABC";

    }
}

class Student {
    String name;
    int roll;

    static String schoolName;

    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return this.name;
    }
}