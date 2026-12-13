package ahorcado;

public class DibujoAhorcado {

    private static final String[] ETAPAS = {

        // 0 fallos
        """
          +---+
          |   |
              |
              |
              |
              |
        =========
        """,

        // 1 fallo
        """
          +---+
          |   |
          O   |
              |
              |
              |
        =========
        """,

        // 2 fallos
        """
          +---+
          |   |
          O   |
          |   |
              |
              |
        =========
        """,

        // 3 fallos
        """
          +---+
          |   |
          O   |
         /|   |
              |
              |
        =========
        """,

        // 4 fallos
        """
          +---+
          |   |
          O   |
         /|\\  |
              |
              |
        =========
        """,

        // 5 fallos
        """
          +---+
          |   |
          O   |
         /|\\  |
         /    |
              |
        =========
        """,

        // 6 fallos
        """
          +---+
          |   |
          O   |
         /|\\  |
         / \\  |
              |
        =========
        """
    };

    public static String representar(int fallos) {
        return ETAPAS[fallos];
    }
}