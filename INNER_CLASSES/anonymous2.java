class Game {
    void Pubg() {
        System.out.println("90-FPS");
    }
}

class GameChild extends Game {
    void Pubg() {
        System.out.println("120-FPS");
    }

    void FreeFire() {
        System.out.println("400-mb");
    }
}

public class anonymous2 {
    public static void main(String[] args) {

        Game obj = new Game() {

            // this Anonymous inner class extends Game class

            void Pubg() {
                System.out.println("150-FPS");
            }
        };

        Game obj1 = new GameChild(){
            // And this will extends GameChild

            void Pubg() {
                System.out.println("180-FPS");
            }
        };

        obj1.Pubg();

    }
}
