import javax.swing.*;

public class Launcher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {  //it will prevent from unwanted error or screen freeze bugs
            @Override
             public void run() {
                new WeatherAppGUI().setVisible(true);
             }
        });
    }
}




