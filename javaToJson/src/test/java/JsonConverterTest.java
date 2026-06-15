import org.example.data.Transaction;
import org.testng.annotations.Test;

public class JsonConverterTest {




    @Test
    void testCanSerializeTransaction(){
        String expected = "{\"id\':\"1\',\'sender\':\'Ene\',\'reccipient\':\'Victor\',\'amount\':\'10\'}";
        Transaction transaction = new Transaction();
        transaction.setId("1");
        transaction.setAmount(BigDecimal.TEN.toString());
        transaction.setSender("Ene");
        transaction. setRecipipient("Victor");
     }

    @Test
    void testCanSerialiseJsonToTransaction(){
        String json = "{\"id\':\"1\',\'sender\':\'Ene\',\'reccipient\':\'Victor\',\'amount\':\'10\'}"};
        Transaction transaction = JsonConverter.desrialize(json);
          assertNotNull(transaction);

}
    @Test
    void testCanDeserialize