// anonymous clas concept in abstract class

abstract class PUBG {
   abstract void Game();
}
public class MainWala7 {
    public static void main(String[] args){

        PUBG Obj = new PUBG(){
            void Game() {
                System.out.println("IN GAME-Anonymous");
            }
        };
    }
}