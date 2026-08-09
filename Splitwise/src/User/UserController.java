package User;

import java.util.ArrayList;
import java.util.List;

public class UserController {
    List<User> users;

    public UserController(){
        users= new ArrayList<>();
    }

    public addUser(User user){
        users.add(user);
    }
    public List<User> getUserList(){
        return users;
    }
    public getUser(String id){
        for(User user: users){
            if(user.getUserId().equals(id)) return user;
        }
        return null;
    }

}
