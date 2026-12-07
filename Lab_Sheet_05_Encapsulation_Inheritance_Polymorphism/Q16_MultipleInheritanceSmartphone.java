// Question 16: Create interfaces Camera and MusicPlayer, and class Smartphone implementing both.

interface Camera { void takePhoto(); }
interface MusicPlayer { void playMusic(); }

class Smartphone implements Camera, MusicPlayer {
    public void takePhoto() { System.out.println("Smartphone taking a 48MP photo."); }
    public void playMusic() { System.out.println("Smartphone playing music."); }
}

public class Q16_MultipleInheritanceSmartphone {
    public static void main(String[] args) {
        Smartphone sp = new Smartphone();
        sp.takePhoto();
        sp.playMusic();
    }
}
