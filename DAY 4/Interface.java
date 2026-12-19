
    interface Camera
    {
        void takePhoto();
    }

    interface MusicPlayer
    {
        void playMusic();
    }

    class SmartPhone implements Camera, MusicPlayer
    {
        public void takePhoto()
        {
            System.out.println("Taking a photo...");
        }

        public void playMusic()
        {
            System.out.println("Playing music...");
        }
    }

    public class Interface{
        public static void main(String[] args)
        {
            SmartPhone s = new SmartPhone();

            s.takePhoto();
            s.playMusic();
        }
    }
