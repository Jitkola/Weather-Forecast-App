import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;

import org.json.simple.JSONObject;

public class WeatherAppGUI extends JFrame {

    private JSONObject weatherData;

    JTextField f1;
    JButton b1;
    JLabel l1,l2, l3, l4, l5, l6, l7;

    public WeatherAppGUI(){

        super("Weather App");

        //when exit it closes the program process
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //setting up the layout of our frame
        setSize(450, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        addGuiComponents();  //we can call it since it consist the GUI of the frame
    }
    private void addGuiComponents(){

        //search feild
        f1 = new JTextField("");
        f1.setBounds(15, 15, 351, 45);
        f1.setFont(new FontUIResource("Dialog", Font.PLAIN, 24));
        add(f1);

        //adding weather image
        l1 = new JLabel(loadImage("src\\assets\\cloudy.png"));
        l1.setBounds(0, 125, 450, 217);
        add(l1);

        //temp text
        l2 = new JLabel("10°C");
        l2.setBounds(0, 350, 450, 54);
        l2.setFont(new Font("Dialog", Font.BOLD, 48));
        l2.setHorizontalAlignment(SwingConstants.CENTER);
        add(l2);

        //weather type
        l3 = new JLabel("Cloudy");
        l3.setBounds(0, 405, 450, 36);
        l3.setFont(new Font("Avant Garde", Font.PLAIN, 32));
        l3.setHorizontalAlignment(SwingConstants.CENTER);
        add(l3);

        //adding humidity img
        l4 = new JLabel(loadImage("src\\assets\\humidity.png"));
        l4.setBounds(15, 500, 74, 66);
        add(l4);

        //humidity text
        l5 = new JLabel("<html><b>Humidity</b> 100%</html>");
        l5.setBounds(90, 500, 85, 55);
        l5.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(l5);

        //windspeed 
        l6 = new JLabel(loadImage("src\\assets\\windspeed.png"));
        l6.setBounds(220, 500, 74, 66);
        add(l6);

        //text
        l7 = new JLabel("<html><b>Windspeed</b> 15km/h</html>");
        l7.setBounds(310, 500, 85, 55);
        l7.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(l7);

        //search button
        b1 = new JButton(loadImage("D:\\WeatherForecastApp\\src\\assets\\search.png"));
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); //changing cursor to hand cursor when hovering over this button
        b1.setBounds(375, 13, 47, 45);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                
                //get user input for the location
                String userInput = f1.getText();

                if(userInput.replaceAll("\\s", "").length() <= 0){
                    return;
                }
                weatherData = WeatherApp.getWeatherData(userInput);
                if(weatherData == null) return; // check if API returned data

                String weatherCondition = (String) weatherData.get("weather_condition");

                switch (weatherCondition) {
                    case "Clear":
                        l1.setIcon(loadImage("src\\assets\\clear.png"));
                        break;
                    
                    case "Cloudy":
                        l1.setIcon(loadImage("src\\assets\\cloudy.png"));
                        break;

                    case "Rain":
                        l1.setIcon(loadImage("src\\assets\\rain.png"));
                        break;

                    case "Snow":
                        l1.setIcon(loadImage("src\\assets\\snow.png"));
                        break;

                    default:
                        break;
                }

                //updating temperature text
                Object tempObj = weatherData.get("temperature");
                if(tempObj != null){
                    double temperature = ((Number) tempObj).doubleValue();
                    l2.setText(temperature + " C");
                }

                l3.setText(weatherCondition);

                //update humidity text
                Object humidityObj = weatherData.get("humidity");
                if(humidityObj != null){
                    long humidity = ((Number) humidityObj).longValue();
                    l5.setText("<html><b>Humidity</b> " + humidity + "%</html>");
                }

                //update windspeed
                Object windObj = weatherData.get("windspeed");
                if(windObj != null){
                    double windspeed = ((Number) windObj).doubleValue();
                    l7.setText("<html><b>Windspeed</b> " + windspeed + "km/h</html>");
                }
            }
        });
        add(b1);

    }

    private ImageIcon loadImage(String resourcePath){
        try {
            //read image file from the path
            BufferedImage image = ImageIO.read(new File(resourcePath));
            return new ImageIcon(image);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Could not find resource");
        return null;
    }
}


