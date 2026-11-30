package com.example.ShoppingCart;

import com.example.Myclass.Stdio;
import java.util.ArrayList;
import java.util.HashMap;

public class Item{
    private static class ItemMap{
        public static HashMap<String,Item> map=new HashMap();
        private static int curr_id_count=0;
    }
    public static ItemMap item_map=new ItemMap();
    public String price;
    public String name;
    public String id;

    public Item(String name_,String price_){
        name=new String(name_);
        price=new String(price_);
        id=toString(item_id_map.size());
        item_id_map.put(id,this);
    }
}

public class ShoppingCart{
    private ArrayList<Item> items;

    public ShoppingCart(){
        items=new ArrayList<Item>();
    }

    public void add_to_cart(Item item){
        items.add(item);
    }

    public String remove_from_cart(String id){
        for(Item item:items){
            if(item.id.equals(id)){
                items.remove(item);
                return "remove successful";
            }
        }
        return "not such item in the cart";
    }

}











