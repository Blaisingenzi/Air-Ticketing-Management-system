package notification;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class OtpNotificationProducer {

    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "OTP_NOTIFICATION_QUEUE";

    public static void publishOtpEvent(String email, String otp) {
        // Always print OTP to server console for visibility
        System.out.println("==================================================");
        System.out.println("  OTP GENERATED");
        System.out.println("  Email : " + email);
        System.out.println("  OTP   : " + otp);
        System.out.println("==================================================");

        // Try ActiveMQ broker first
        Connection connection = null;
        try {
            ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
            factory.setConnectResponseTimeout(2000);
            connection = factory.createConnection();
            connection.start();
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue(QUEUE_NAME);
            MessageProducer producer = session.createProducer(destination);
            producer.setDeliveryMode(DeliveryMode.PERSISTENT);
            producer.send(session.createTextMessage(email + "|" + otp));
            System.out.println("[INFO] OTP event published to ActiveMQ queue.");
            session.close();
        } catch (Exception ex) {
            // ActiveMQ not running - send email directly
            EmailSender.sendOtp(email, otp);
        } finally {
            if (connection != null) {
                try { connection.close(); } catch (Exception e) {}
            }
        }
    }
}
