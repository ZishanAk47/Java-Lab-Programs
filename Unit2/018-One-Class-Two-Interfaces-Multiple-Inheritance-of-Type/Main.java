interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playSong(String song);
}

class SmartPhone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("SmartPhone: photo taken");
    }

     public void playSong(String song) {
         System.out.println("SmartPhone: playing " + song);
     }

     void call(String number) {
         System.out.println("SmartPhone: calling " + number);
     }
}

public class Main {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        Camera cam = phone; // same object seen as a Camera
        MusicPlayer mp = phone; // same object seen as a MusicPlayer
        cam.takePhoto();
        mp.playSong("Vande Mataram");
        phone.call("98480 12345");
        System.out.println("phone instanceof Camera? " + (phone instanceof Camera));
        System.out.println("phone instanceof MusicPlayer? " + (phone instanceof MusicPlayer));
        // cam.playSong("x"); // error: cannot find symbol (Camera has no playSong)
    }
} // END OF PROGRAM