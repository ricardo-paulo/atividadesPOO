package ricardo_paulo.net;

import java.security.InvalidParameterException;

public class Exercise {

    private String exerciseName;
    private int sets;
    private int repetitions;

    public Exercise(String exerciseName, int sets, int repetitions) {
        setExerciseName(exerciseName);
        setSets(sets);
        setRepetitions(repetitions);
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName) {
        if (!exerciseName.trim().isBlank()) {
            this.exerciseName = exerciseName;
        } else {
            throw new InvalidParameterException("Nome de exercício inválido.");
        }
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        if (sets > 0) {
            this.sets = sets;
        } else {
            throw new InvalidParameterException("Número de séries inválido");
        }
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        if (repetitions > 0) {
            this.repetitions = repetitions;
        } else {
            throw new InvalidParameterException("Número de repetições inválido.");
        }
    }

    public void alterExercise(String exerciseName, int sets, int repetitions) {
        setExerciseName(exerciseName);
        setSets(sets);
        setRepetitions(repetitions);
    }

    public void totalVolume() {
        showExercise();
        System.out.println(sets * repetitions);
    }

    public void showExercise() {
        System.out.println(exerciseName);
        System.out.println(sets);
        System.out.println(repetitions);
    }
}
