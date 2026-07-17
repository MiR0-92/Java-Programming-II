package application;

import java.util.HashMap;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class PartiesApplication extends Application {

    @Override
    public void start(Stage window){
        Data data = new Data();
        NumberAxis xAxis = new NumberAxis(1968,2008,4);
        NumberAxis yAxis = new NumberAxis(0,30,5);
        LineChart<Number, Number> lineChart =new LineChart<>(xAxis,yAxis);
        lineChart.setPrefSize(640, 480);
        lineChart.setTitle("Relative support of the parties");
        HashMap<String,HashMap<Integer,Double>> values = data.readData();
        
        values.keySet().stream().forEach(party -> {
            XYChart.Series dataEntry = new XYChart.Series<>();
            dataEntry.setName(party);

            values.get(party).entrySet().stream().forEach(pair -> {
                dataEntry.getData().add(new XYChart.Data(pair.getKey(),pair.getValue()));
            });
            lineChart.getData().add(dataEntry);
        });
        


        Scene view = new Scene(lineChart,640,480);
        window.setTitle("LineChartPractise");
        window.setScene(view);
        window.show();
    }
    public static void main(String[] args) {
         launch(PartiesApplication.class);
   }
        

}
