package DCS_FuzzyLab;

import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

/**
 * UDP CHAT (complete). Run two identical terminals with ports swapped:
 *   Same PC : java UdpChat 5001 5002          and      java UdpChat 5002 5001
 *   Two PCs : java UdpChat 5001 5001 <other-PC-IP>   (on both PCs, each with the other's IP)
 * Args: <myListeningPort> <destinationPort> [destinationHost = localhost]
 */
public class UdpChat extends JFrame {

    private final DatagramSocket socket;     // ONE socket: bound to my port, used to receive AND send
    private final InetAddress destAddr;      // who I talk to
    private final int destPort;

    private final JTextArea area = new JTextArea();        // received + sent messages, in order
    private final JTextField input = new JTextField();     // message being typed
    private final JButton send = new JButton("Send");

    public UdpChat(int myPort, String destHost, int destPort) throws Exception {
        super("UDP Chat - listening on port " + myPort);
        this.destAddr = InetAddress.getByName(destHost);
        this.destPort = destPort;
        this.socket = new DatagramSocket(myPort);          // port I LISTEN on

        // ---------- GUI ----------
        area.setEditable(false);
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        send.addActionListener(e -> sendMessage());        // click Send
        input.addActionListener(e -> sendMessage());       // or press Enter

        setSize(450, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        // ---------- THREAD 1: LISTENING ----------
        Thread listener = new Thread(this::listenLoop);
        listener.setDaemon(true);
        listener.start();
    }

    // THREAD 1 body: receives forever (receive() blocks, so it must not run on the GUI thread)
    private void listenLoop() {
        try {
            while (true) {
                byte[] buf = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buf, buf.length);
                socket.receive(packet);                                   // <<< RECEIVE
                String msg = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                show("> " + msg);                                         // incoming = ">"
            }
        } catch (Exception e) {
            if (!socket.isClosed()) e.printStackTrace();
        }
    }

    private void sendMessage() {
        final String text = input.getText().trim();
        if (text.isEmpty()) return;
        input.setText("");
        new Thread(() -> {
            try {
                byte[] data = text.getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(data, data.length, destAddr, destPort));   // <<< SEND
                show(">> " + text);                                       // outgoing = ">>"
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void show(String line) {
        SwingUtilities.invokeLater(() -> {
            area.append(line + "\n");
            area.setCaretPosition(area.getDocument().getLength());        // auto-scroll
        });
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Usage: java UdpChat <myPort> <destPort> [destHost]");
            return;
        }
        String host = args.length > 2 ? args[2] : "localhost";
        new UdpChat(Integer.parseInt(args[0]), host, Integer.parseInt(args[1]));
    }
}