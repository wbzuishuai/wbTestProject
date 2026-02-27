package wangbo.tacocloud.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import wangbo.tacocloud.Entity.Ingredient;
import wangbo.tacocloud.Entity.Ingredient.Type;
import wangbo.tacocloud.Entity.Taco;
import wangbo.tacocloud.Entity.TacoOrder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("design")
@SessionAttributes("tacoOrder")
public class DesignTacoController {

    @ModelAttribute
    public void addIngredientToModel(Model model){
        List<Ingredient> ingredients = Arrays.asList(
                new Ingredient("FLTO","软饼", Type.WRAP),
                new Ingredient("COTO","脆饼", Type.WRAP),
                new Ingredient("GRBF","牛肉", Type.PROTEIN),
                new Ingredient("CARN","猪肉", Type.PROTEIN),
                new Ingredient("TMTO","番茄", Type.VEGGIES),
                new Ingredient("LETC","生菜", Type.VEGGIES),
                new Ingredient("CHED","浓奶酪", Type.CHEESE),
                new Ingredient("JACK","淡奶酪", Type.CHEESE),
                new Ingredient("SLSA","莎莎酱", Type.SAUCE),
                new Ingredient("SRCR","酸奶油", Type.SAUCE)
        );
        Type[] types = Ingredient.Type.values();
        for(Type type:types){
            model.addAttribute(type.toString().toLowerCase(),filterByType(ingredients,type));
        }
    }

    @ModelAttribute(name = "tacoOrder")
    public TacoOrder order(){
        return new TacoOrder();
    }

    @ModelAttribute(name = "taco")
    public Taco taco(){
        return new Taco();
    }

    @GetMapping
    public String showDesignForm(){
        return "design";
    }

    private Iterable<Ingredient> filterByType(List<Ingredient> ingredients,Type type){
        return ingredients.stream().filter(x -> x.getType().equals(type)).collect(Collectors.toList());
    }

    @PostMapping
    public String processTaco(@Valid Taco taco, Errors errors, @ModelAttribute TacoOrder tacoOrder) {
        if (errors.hasErrors())
            return "design";

        tacoOrder.addTaco(taco);
        log.info("Processing taco: {}", taco);
        return "redirect:/orders/current";
    }

}
