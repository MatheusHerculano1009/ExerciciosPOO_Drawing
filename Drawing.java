
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Drawing extends Application {

    public void start (Stage stage){

        Pane p = new Pane();
        Scene scene = new Scene(p, 800, 400);

        Rectangle retangulo = new Rectangle(150, 175);
        retangulo.setFill(null);
        retangulo.setStroke(Color.BLACK);
        retangulo.setStrokeWidth(2);
        retangulo.relocate(25, 100);

        Line linha1 = new Line(25, 100, 100, 50);
        Line linha2 = new Line(175, 100, 100, 50);
        
        p.getChildren().addAll(retangulo, linha1, linha2);

        float largura = 250;
        float altura = 150;
        float altura2 = 150;
        while (largura > 5){
            Ellipse elipse = new Ellipse();
            elipse.setFill(null);
            elipse.setStroke(Color.BLACK);
            elipse.setStrokeWidth(1);
            elipse.relocate(350, 100);

            elipse.setCenterX(150);
            elipse.setCenterY(100);

            elipse.setRadiusX(largura); 
            elipse.setRadiusY(altura); 

            Ellipse elipse2 = new Ellipse();
            elipse2.setFill(null);
            elipse2.setStroke(Color.BLACK);
            elipse2.setStrokeWidth(1);
            elipse2.relocate(350, 100);

            elipse2.setCenterX(150);
            elipse2.setCenterY(100);

            elipse2.setRadiusX(largura); 
            elipse2.setRadiusY(altura2); 

            largura -= 5;
            altura2 -=5;
            p.getChildren().addAll(elipse, elipse2);
        }

        stage.setScene(scene);
        stage.show();
    }

    public static void main (String [] args){
        Application.launch(Drawing.class, args);
    }
}