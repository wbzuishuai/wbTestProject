package wangbo.tacocloud.util;


import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import wangbo.tacocloud.Entity.Ingredient;
import wangbo.tacocloud.Entity.Ingredient.*;

@Component
public class IngredientByIdConverter implements Converter<String, Ingredient> {

    private Map<String, Ingredient> ingredientMap = new HashMap<>();

    public IngredientByIdConverter() {
        ingredientMap.put("FLTO",
                new Ingredient("FLTO", "软饼", Type.WRAP));
        ingredientMap.put("COTO",
                new Ingredient("COTO", "脆饼", Type.WRAP));
        ingredientMap.put("GRBF",
                new Ingredient("GRBF", "牛肉", Type.PROTEIN));
        ingredientMap.put("CARN",
                new Ingredient("CARN", "猪肉", Type.PROTEIN));
        ingredientMap.put("TMTO",
                new Ingredient("TMTO", "番茄", Type.VEGGIES));
        ingredientMap.put("LETC",
                new Ingredient("LETC", "生菜", Type.VEGGIES));
        ingredientMap.put("CHED",
                new Ingredient("CHED", "浓奶酪", Type.CHEESE));
        ingredientMap.put("JACK",
                new Ingredient("JACK", "淡奶酪", Type.CHEESE));
        ingredientMap.put("SLSA",
                new Ingredient("SLSA", "莎莎酱", Type.SAUCE));
        ingredientMap.put("SRCR",
                new Ingredient("SRCR", "酸奶油", Type.SAUCE));
    }

    @Override
    public Ingredient convert(String id) {
        return ingredientMap.get(id);
    }

}
