import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
//to achieve Serializable we implement the Serializable interface
 class User implements Serializable {
    String username="Surabhi";
    transient String password="0614";
}
public class TransientDemo{
    public static void main(String[] args)throws Exception {
        User user=new User();
        ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("user.ser"));
        //converting obj to file so we use ObjectOutputStream to send it to the output
        oos.writeObject(user);
        oos.close();
    }
}



