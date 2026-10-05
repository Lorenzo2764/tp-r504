import java.io.*;
import java.net.*;

public class ClientTCP3
{
	public static void main( String[] args )
	{
		try
		{
			Socket socket = new Socket( "localhost", 2016 );
			DataOutputStream dOut = new DataOutputStream( socket.getOutputStream() );
			DataInputStream dIn = new DataInputStream( socket.getInputStream() );

			// envoi du message (1er argument de la ligne de commande)
			dOut.writeUTF( args[0] );

			// attente et affichage de la réponse
			String rev = dIn.readUTF();
			System.out.println( "Reponse: " + rev );

			socket.close();
		}
		catch( Exception ex )
		{
			System.out.println( "erreur !" );
			ex.printStackTrace();
		}
	}
}
