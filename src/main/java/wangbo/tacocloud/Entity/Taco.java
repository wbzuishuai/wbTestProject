package wangbo.tacocloud.Entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Taco {
    @NotNull
    @Size(min = 2,message = "名字至少为两个字")
    @Size(max = 8,message = "名字最多为八个字")
    private String name;
    @NotNull
    @Size(min = 1,message = "请至少选择一个配料")
    private List<Ingredient> ingredients;
    private Long id;
    private Date createAt = new Date();
}
