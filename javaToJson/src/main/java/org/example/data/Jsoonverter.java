package org.example.data;
import com.fasterml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.LocalDateTime;


public class Jsoonverter {
    public static String serialize(Transaction transaction){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(transaction);
            return json;

        }
        catch (JsonProcessingException ex){
            throw new TransactionSerializationException(String.format("failed to serialize transaction with message: %s" ));

        }
    }

    public static Transaction deserialize(String Json){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            Transaction transaction = objectMapper.readValue(json, Transaction.class);
            return transaction);

        }
        catch{

        }
    }
    public static Time(String[] args) {
            try {
                // 1. Initialize ObjectMapper and register the Java 8 Time module
                ObjectMapper mapper = new ObjectMapper();
                mapper.registerModule(new JavaTimeModule());

                // 2. Create a dummy transaction object
                LocalDateTime now = LocalDateTime.of(2026, 6, 15, 16, 30, 0);
                Transaction tx = new Transaction("TX-1001", 250.75, now);

                // 3. Serialize the Java object to a JSON string
                String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(tx);

                // 4. Print the result to verify the field is included
                System.out.println(jsonOutput);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }



}
}
