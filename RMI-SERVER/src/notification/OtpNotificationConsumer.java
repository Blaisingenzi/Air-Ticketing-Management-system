package notification;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class OtpNotificationConsumer implements Runnable {

    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "OTP_NOTIFICATION_QUEUE";

    @Override
    public void run() {
        Connection connection = null;
        try {
            ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
            factory.setConnectResponseTimeout(3000);
            connection = factory.createConnection();
            connection.start();
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue(QUEUE_NAME);
            MessageConsumer consumer = session.createConsumer(destination);
            System.out.println("[INFO] OTP Consumer listening on queue: " + QUEUE_NAME);
            while (true) {
                Message msg = consumer.receive(5000);
                if (msg instanceof TextMessage) {
                    String payload = ((TextMessage) msg).getText();
                    String[] parts = payload.split("\\|");
                    if (parts.length == 2) {
                        EmailSender.sendOtp(parts[0], parts[1]);
                    }
                }
            }
        } catch (Exception ex) {
            // ActiveMQ unavailable - silent fallback, OTP sent directly via email
        } finally {
            if (connection != null) {
                try { connection.close(); } catch (Exception e) {}
            }
        }
    }
}
