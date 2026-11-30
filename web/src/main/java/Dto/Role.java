package Dto;
import com.lovapinto.MyEntity;

@MyEntity
public class Role {
    private int id;
    private String type;

    public Role(int id, String type) {
        this.id = id;
        this.type = type;
    }
    public Role() {
    }

    public String getType() {
        return type;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setType(String type) {
        this.type = type;
    }

}