public class Exercise {
  public static void main(String[] args) {
    Time t1 = new Time();
      Time t2 = new Time(555550000);
      Time t3 = new Time(5, 23, 55);
      System.out.println(t1.getHour() + ":" + t1.getMinute() + ":" + t1.getSecond());
      System.out.println(t2.getHour() + ":" + t2.getMinute() + ":" + t2.getSecond());
      System.out.println(t3.getHour() + ":" + t3.getMinute() + ":" + t3.getSecond());
  }
}

class Time {
  private int hour;
  private int minute;
  private int second;
  public int getHour(){
    return hour;
  }
  public int getMinute(){
    return minute;
  }
  public int getSecond(){
    return second;
  }
  public Time(){
    setTime(System.currentTimeMillis());
  }
  public Time(long elapsedTime){
    setTime(elapsedTime);
  }
  public Time(int hour, int minute, int second){
    this.hour = hour;
    this.minute = minute;
    this.second = second;
  }
  public void setTime(long elapsedTime){
    long totalSeconds = elapsedTime / 1000;
    second = (int)(totalSeconds % 60);
    long totalMinutes = totalSeconds / 60;
    minute = (int)(totalMinutes % 60);
    long totalHours = totalMinutes / 60;
    hour = (int)(totalHours % 24);
  }
}