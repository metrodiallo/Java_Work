package UDP_protocol;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

/**
 * This program demonstrates a UDP server
 * @author jl922223
 * @version 1.0
 * @since 2020-12-12
 */
public class udp_Server {
    private int sendPort;
    private int recvPort;
 
    public udp_Server(int sendPort, int recvPort) throws SocketException, IOException {
        this.sendPort = sendPort;
        this.recvPort = recvPort;
    }
    /**
     * The start method listen to incoming messages from the client
     * @throws IOException
     */
    private void start() throws Exception {
    	// Initiating the Datagram Socket on receive port
		DatagramSocket udpSocket = new DatagramSocket(recvPort);

        byte[] buf = new byte[256];
		/* Initiating DatagramPacket - Parameters are:
		 * 1-buffer for holding the incoming datagram.
		 * 2-length the number of bytes to read.
		 */
		 DatagramPacket receivePacket = new DatagramPacket(buf, buf.length);
    
	
        // Fetch the packet data using DatagramSocket object receive method
        udpSocket.receive(receivePacket);
        
        // Print the message contents
        String msg = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
        System.out.println("Message from Client: " + msg);
		
        // Close the DatagramSocket
        udpSocket.close();
        
        // send a reply to client
        replyToClient(receivePacket.getAddress(), msg.toUpperCase());
    }
    
    /**
	 * The replyToClient method use to reply to client
     * @param clientAddress
     * @param msgtoUpperCase
     * @throws IOException
     */
    private void replyToClient(InetAddress clientAddress, String msgtoUpperCase) throws IOException {
    	// Initiate the Datagram Socket 
		DatagramSocket udpSocket = new DatagramSocket();
		
		/* Encapsulate user input in a Datagram Packet using DatagramPacket
		 * for DatagramPacket you need Parameters:
		 * send packet. 
		 * data.length = packet length.
		 * address = destination address (IP and port).
		 */
		byte[] sendData = msgtoUpperCase.getBytes();
		DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, sendPort);
		
        // Send the packet using DatagramSocket Initiated object
        udpSocket.send(sendPacket);                    
        // Close the DatagramSocket
        udpSocket.close();
	}

	public static void main(String[] args) throws Exception {
		// set the server address (IP) and send/receive ports
		System.out.println("-- Running UDP Client at " + InetAddress.getLocalHost() + " --");
		InetAddress ipAddress = InetAddress.getLocalHost();  // local IP address
		int sendPort = 7076; // use to send datagram out to server
		int recvPort = 7077; // use to listen to datagram sent from server
        udp_Server server = new udp_Server(sendPort, recvPort);
        server.start();
    }
}