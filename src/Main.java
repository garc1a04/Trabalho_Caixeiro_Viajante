package src;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {        
       if (args.length < 1) {
            throw new IllegalArgumentException(
             "informe o arquivo de entrada. Ex. funcional: java .\\src\\Main.java ./dados/usa13509.txt"
            );
        }

        System.out.println(args[0]);
        In in = new In(args[0]);
        int width = in.readInt();
        int height = in.readInt();

        List<Point> points = new ArrayList<>();
        while (!in.isEmpty()) {
            points.add(new Point(in.readDouble(), in.readDouble()));
        }

        StdOut.println("Instancia TSP carregada:");
        StdOut.println("- dimensoes: " + width + " x " + height);
        StdOut.println("- numero de pontos: " + points.size());

        Tour nearest = new Tour();
        Tour smallest = new Tour();

        try {
            for (Point point : points) {
                nearest.insertNearest(point);
                smallest.insertSmallest(point);
            }
        }
        catch (UnsupportedOperationException exception) {
            StdOut.println();
            StdOut.println("Implementacao pendente em Tour.java:");
            StdOut.println(exception.getMessage());
            StdOut.println("Complete insertNearest e insertSmallest e execute novamente.");
            return;
        }

        StdOut.println();
        StdOut.printf("Nearest insertion: tamanho = %d, comprimento = %.4f\n",
                nearest.size(), nearest.length());
        StdOut.printf("Smallest insertion: tamanho = %d, comprimento = %.4f\n",
                smallest.size(), smallest.length());
        TSPVisualizer.showTours(width, height, points, nearest, smallest);
    }
}


/*
600 600
110.0 225.0
161.0 280.0
325.0 554.0
490.0 285.0
157.0 443.0
283.0 379.0
397.0 566.0
306.0 360.0
343.0 110.0
552.0 199.0
*/