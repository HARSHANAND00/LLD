package CarRentalSystem.Model;

import lombok.Getter;

@Getter
public class User {
    String Id;
    String Name;
    public User(String Id, String Name){
        this.Id=Id;
        this.Name=Name;
    }
}
