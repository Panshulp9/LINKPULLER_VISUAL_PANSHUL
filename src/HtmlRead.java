import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;
import java.util.ArrayList;

public class HtmlRead {
    JFrame frame;
    JTextField urlInput;
    JTextField filterInput;
    JTextArea output;

    ArrayList<String> allLinks = new ArrayList<String>();
    ArrayList<String> filteredLinks = new ArrayList<String>();

    public static void main(String[] args) {
        HtmlRead html = new HtmlRead();
    }

    public HtmlRead() {
        frame = new JFrame("HTML link reader");
        frame.setSize(800,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new GridLayout(2,2));

        topPanel.add(new JLabel("Enter URL: "));
        urlInput = new JTextField();
        topPanel.add(urlInput);

        topPanel.add(new JLabel("Search Word"));
        filterInput = new JTextField();
        topPanel.add(filterInput);

        frame.add(topPanel, BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);

        JScrollPane scroll = new JScrollPane(output);
        frame.add(scroll, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton enterButton = new JButton("Enter");
      //  enterButton.addActionListener(new ButtonClickListener());
        JButton deleteButton = new JButton("Delete");
      //  deleteButton.addActionListener(new ButtonClickListener());
        JButton submitButton = new JButton("Submit");
     //   submitButton.addActionListener(new ButtonClickListener());


        buttonPanel.add(enterButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(submitButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                readLinks();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                output.setText("");
                urlInput.setText("");
                filterInput.setText("");
                allLinks.clear();               //https://www.geeksforgeeks.org/java/list-clear-method-in-java-with-examples/
            }
        });
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                output.setText(urlInput.getText());
            }
        });


        frame.setVisible(true);
    }

    public void readLinks(){
        String chosenLink = urlInput.getText();
        output.setText("");
        allLinks.clear();
        System.out.println(chosenLink);
        try{
            System.out.print("hello \n");
            URL url = new URL(chosenLink);

            URLConnection urlc =  url.openConnection();
            urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
            //System.out.println(urlc.getResponseMessage());

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(urlc.getInputStream()));
            String line;


            while ((line = reader.readLine()) != null) {
                int startIndex = line.indexOf("href=");
                while (startIndex != -1) {
                    System.out.println(line);
                    int firstQuote = line.indexOf('\'', startIndex);
                    if (firstQuote == -1){
                        firstQuote = line.indexOf('"', startIndex);
                    }
                    if(firstQuote ==-1){
                        break;
                    }
                    int secondQuote = line.indexOf(line.charAt(firstQuote), firstQuote + 1);
                    if(secondQuote == -1){
                        break;
                    }
                    String link = line.substring(firstQuote+1, secondQuote);
                    System.out.println("Found link: " + link);
                    if (!link.isEmpty()) {
                       // URL completeURL = new URL(url, link);
                        allLinks.add(link.toString());

                    }
                    startIndex = line.indexOf("href=", secondQuote + 1);

                }
                String filterWord = filterInput.getText();

                int countFL = 0;
                if (chosenLink.contains(filterWord)){
                    filteredLinks.add(chosenLink.toString());

                }


            }
            reader.close();
            for (String link : allLinks) {
                output.append(link + "\n");
            }
            for (String newlink: filteredLinks){
                output.append(newlink + "/n");
            }
            output.append("\nTotal links: " + allLinks.size());
            output.append("\nTotal links: " + filteredLinks.size());


        }

        catch (Exception ex){
            output.setText("Error: " + ex);
        }
    }


}
