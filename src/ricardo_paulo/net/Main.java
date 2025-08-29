package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Exercise myExercise = new Exercise("Agachamento", 5, 5);
        myExercise.showExercise();
        myExercise.alterExercise("Supino com barra", 10, 7);
        myExercise.showExercise();
    }
}
