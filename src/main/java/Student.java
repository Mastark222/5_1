public class Student {

  private String Name;
  private int Age;
  private String Urodzenie;
  
  public Student(String name, int age, String urodzenie) 
  {
    this.Name = name;
    this.Age = age;
    this.Urodzenie = urodzenie;
  }

  public String GetName() {return Name;}
  public int GetAge() {return Age;}
  public String GetUrodzenie() {return Urodzenie;}

  public String ToString() {
    return Name + " " + Age + " " + Urodzenie;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 3)
      return new Student ("Parse Error", -2, "Parse Error");
    return new Student (data[0] + " " +, data[1] + " " +, Integer.parseInt(data[2]) );
  }
}