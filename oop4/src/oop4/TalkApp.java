package oop4;

public class TalkApp {
    public static void main(String[] args) {
        Talk meetings = new Talk("Meeting");
        Talk demo = new Talk("demo");
        System.out.println(demo.getName());
        System.out.println(meetings.getName());
        demo.setName(meetings.getName());
    }
}
