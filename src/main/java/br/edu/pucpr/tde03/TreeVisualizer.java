
package br.edu.pucpr.tde03;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.application.Platform;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;


public class TreeVisualizer extends Application {


    static class Node { char letter;Node left;Node right;

        public Node(char letter) {
            this.letter = letter;
        }
    }

    // Árvore binária do Código Morse
    static class MorseBST {
        private Node root;

        public MorseBST() {
            root = new Node(' ');
        }


        public void insert(char letter, String morseCode) {
            Node current = root;

            for (char symbol : morseCode.toCharArray()) {
                if (symbol == '.') {
                    if (current.left == null) {
                        current.left = new Node(' ');
                    }
                    current = current.left;

                } else if (symbol == '-') {
                    if (current.right == null) {
                        current.right = new Node(' ');
                    }
                    current = current.right;
                }
            }

            current.letter = letter;
        }


        public char decodeLetter(String morseCode) {
            Node current = root;

            for (char symbol : morseCode.toCharArray()) {
                if (symbol == '.') {
                    current = current.left;
                } else if (symbol == '-') {
                    current = current.right;
                } else {
                    return '?';
                }

                if (current == null) {
                    return '?';
                }
            }

            return current.letter == ' ' ? '?' : current.letter;
        }

        public String decode(String morseText) {
            if (morseText == null || morseText.trim().isEmpty()) {
                return "";
            }

            StringBuilder result = new StringBuilder();
            String[] words = morseText.trim().split("\\s*/\\s*");

            for (int i = 0; i < words.length; i++) {
                String[] letters = words[i].trim().split("\\s+");

                for (String code : letters) {
                    result.append(decodeLetter(code));
                }

                if (i < words.length - 1) {
                    result.append(" ");
                }
            }

            return result.toString();
        }


        public int getHeight() {
            return getHeight(root);
        }

        private int getHeight(Node node) {
            if (node == null) {
                return 0;
            }

            return 1 + Math.max(getHeight(node.left), getHeight(node.right)
            );
        }


        public void drawTree(Canvas canvas) {
            GraphicsContext gc = canvas.getGraphicsContext2D();

            gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(2);

            drawNode(gc, root, canvas.getWidth() / 2, 40, canvas.getWidth() / 4
            );
        }

        private void drawNode(GraphicsContext gc, Node node, double x, double y, double xOffset) {

            if (node == null) {
                return;
            }

            if (node.left != null) {
                double newX = x - xOffset;
                double newY = y + 120;

                gc.strokeLine(x, y + 15, newX, newY - 15);
                drawNode(gc, node.left, newX, newY, xOffset / 2);
            }

            if (node.right != null) {
                double newX = x + xOffset;
                double newY = y + 120;

                gc.strokeLine(x, y + 15, newX, newY - 15);
                drawNode(gc, node.right, newX, newY, xOffset / 2);
            }

            gc.setFill(Color.LIGHTBLUE);
            gc.fillOval(x - 15, y - 15, 30, 30);

            gc.setStroke(Color.BLACK);
            gc.strokeOval(x - 15, y - 15, 30, 30);

            gc.setFill(Color.BLACK);
            gc.fillText(
                    node.letter == ' ' ? "" : String.valueOf(node.letter),
                    x - 5, y + 5
            );
        }
    }

    // Insere o alfabeto na árvore
    private void insertAlphabet(MorseBST tree) {
        String[] alphabet = {
                "A:.-", "B:-...", "C:-.-.", "D:-..",
                "E:.", "F:..-.", "G:--.", "H:....",
                "I:..", "J:.---", "K:-.-", "L:.-..",
                "M:--", "N:-.", "O:---", "P:.--.",
                "Q:--.-", "R:.-.", "S:...", "T:-",
                "U:..-", "V:...-", "W:.--", "X:-..-",
                "Y:-.--", "Z:--.."
        };

        for (String item : alphabet) {
            String[] parts = item.split(":");
            tree.insert(parts[0].charAt(0), parts[1]);
        }
    }



    private void tocarTom(SourceDataLine audioLine, int duracaoMs) {
        int taxaAmostragem = 44100;
        int frequencia = 650;
        int totalAmostras = taxaAmostragem * duracaoMs / 1000;

        byte[] dados = new byte[totalAmostras * 2];

        for (int i = 0; i < totalAmostras; i++) {
            double tempo = (double) i / taxaAmostragem;
            double onda = Math.sin(2 * Math.PI * frequencia * tempo);


            double fade = Math.min(1.0,
                    Math.min(i, totalAmostras - 1 - i) / 220.0);

            short amostra = (short) (onda * 12000 * fade);

            dados[i * 2] = (byte) (amostra & 0xff);
            dados[i * 2 + 1] = (byte) ((amostra >> 8) & 0xff);
        }

        audioLine.write(dados, 0, dados.length);
    }


    private void reproduzirMorse(String codigo) throws Exception {
        int unidade = 120;

        AudioFormat formato = new AudioFormat(
                44100, 16, 1, true, false
        );

        try (SourceDataLine audioLine =
                     AudioSystem.getSourceDataLine(formato)) {

            audioLine.open(formato);
            audioLine.start();

            String[] palavras = codigo.trim().split("\\s*/\\s*");

            for (int p = 0; p < palavras.length; p++) {
                String[] letras = palavras[p].trim().split("\\s+");

                for (int l = 0; l < letras.length; l++) {
                    String letra = letras[l];

                    for (int i = 0; i < letra.length(); i++) {
                        char simbolo = letra.charAt(i);

                        if (simbolo == '.') {
                            tocarTom(audioLine, unidade);
                        } else if (simbolo == '-') {
                            tocarTom(audioLine, unidade * 3);
                        } else {
                            throw new IllegalArgumentException(
                                    "Código Morse inválido."
                            );
                        }


                        if (i < letra.length() - 1) {
                            tocarTom(audioLine, 0);
                            Thread.sleep(unidade);
                        }
                    }


                    if (l < letras.length - 1) {
                        Thread.sleep(unidade * 3);
                    }
                }


                if (p < palavras.length - 1) {
                    Thread.sleep(unidade * 7);
                }
            }

            audioLine.drain();
        }
    }


    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TDE 02 - Código Morse");

        MorseBST tree = new MorseBST();
        insertAlphabet(tree);

        Label instruction = new Label(
                "Digite uma sequência em Código Morse:"
        );

        TextField inputField = new TextField();
        inputField.setPromptText("Exemplo: ... --- ...");

        Button decodeButton = new Button("Decodificar");
        Button soundButton = new Button("Reproduzir Som");
        Label resultLabel = new Label("Resultado:");

        decodeButton.setOnAction(event -> {
            String result = tree.decode(inputField.getText());
            resultLabel.setText("Resultado: " + result);
            System.out.println("Palavra decodificada: " + result);
        });


        soundButton.setOnAction(event -> {
            String codigo = inputField.getText().trim();

            if (codigo.isEmpty()) {
                resultLabel.setText("Digite um Código Morse.");
                return;
            }

            if (!codigo.matches("[.\\- /]+") ||
                    !codigo.contains(".") && !codigo.contains("-")) {
                resultLabel.setText("Código Morse inválido.");
                return;
            }

            soundButton.setDisable(true);
            resultLabel.setText("Reproduzindo Código Morse...");

            Thread audioThread = new Thread(() -> {
                try {
                    reproduzirMorse(codigo);

                    Platform.runLater(() -> {
                        resultLabel.setText(
                                "Resultado: " + tree.decode(codigo)
                        );
                    });

                } catch (Exception e) {
                    Platform.runLater(() -> {
                        resultLabel.setText(
                                "Erro ao reproduzir o som: " + e.getMessage()
                        );
                    });

                } finally {
                    Platform.runLater(() -> {
                        soundButton.setDisable(false);
                    });
                }
            });

            audioThread.setDaemon(true);
            audioThread.start();
        });


        Label treeTitle = new Label("Árvore Binária do Código Morse");

        int height = tree.getHeight();
        int canvasHeight = 100 + height * 120;
        int canvasWidth = 900;

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        tree.drawTree(canvas);

        ScrollPane scrollPane = new ScrollPane(canvas);
        scrollPane.setPrefViewportHeight(500);
        scrollPane.setPannable(true);

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(instruction, inputField, decodeButton, soundButton, resultLabel, treeTitle, scrollPane
        );

        Scene scene = new Scene(layout, 950, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
        scrollPane.setHvalue(0.5);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
