import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChatFrame extends JFrame {
    private JComboBox<String> senderComboBox;
    private JTextArea chatArea;
    private JButton senderButton;
    private JTextArea inputArea;

    public ChatFrame() {
        setTitle("Мой чат дз");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initializeComponents();
        setupLayout();
        setupEventListeners();
    }

    private void initializeComponents(){
       //создаю список людей
        senderComboBox = new JComboBox<>(new String[]{"Амина","Алина"});
       //создаю кнопку
        senderButton = new JButton("Отправить сообщение");
        inputArea = new JTextArea();
        chatArea = new JTextArea();

        chatArea.setEditable(false);
        inputArea.setRows(3);
    }
    //расположение элементов
    private void setupLayout(){
        //верх это список
        JPanel topPanel = new JPanel();
        topPanel.add(senderComboBox);
        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(chatArea),BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(senderButton, BorderLayout.EAST);
        bottomPanel.add(new JScrollPane(inputArea), BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

    }

    private void setupEventListeners(){
        senderButton.addActionListener( e -> {
            String time = new SimpleDateFormat("HH:mm").format(new Date());
            String text = inputArea.getText();
            String selectedSender = (String) senderComboBox.getSelectedItem();
            chatArea.append(time+ " "+ selectedSender+ ": "+ text+ "\n");
            //чтобы очищалось поле
            inputArea.setText("");
        });
    }
}
