package jp.gihyo.projava.smartfridgemanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class SmartFridgeController {

    @Autowired
    private FoodItemRepository repository;

    @GetMapping("/items")//アクセスされたときにここのメソッドを実行する目印
    public String showItemList(Model model){

        List<FoodItem> items = repository.findAll();

        model.addAttribute("items",items);

        return "item-list"; //templatesフォルダの中にあるitem-list.htmlを表示
    }
}
