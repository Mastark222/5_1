import java.io.IOException;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      s.addStudent(new Student("Krzysztof", 20, "1999-12-12"));
      s.addStudent(new Student("Janusz", 40, "1980-01-01"));

      
      for(Student current : s.getStudents()) {
        System.out.println(current.ToString());
      }
    } catch (IOException e) {

    }
  }
}