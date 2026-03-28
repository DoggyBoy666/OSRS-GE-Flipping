package com.osrs.templates;

public class Item {
    private String item_name;
    private int buy_price;
    private int sell_price;
    private int price_difference;
    private int quantity_purchased;
    private int total_value;

    public Item (String item_name, int buy_price, int quantity_purchased) {
        this.item_name = item_name;
        this.buy_price = buy_price;
        this.sell_price = 0;
        this.quantity_purchased = quantity_purchased;
        set_price_difference();
        calculate_total_value();
    }

    // Item Name functions
    public String get_item_name() {
        return item_name;
    }

    public void update_item_name(String newItemName) {
        item_name = newItemName;
    }

    // Buy price functions
    public int get_buy_price() {
        return buy_price;
    }

    public void update_buy_price(int newBuyPrice) {
        buy_price = newBuyPrice;
    }

    // Sell price functions
    public int get_sell_price() {
        return sell_price;
    }

    public void set_sell_price(int sellPrice) {
        sell_price = sellPrice;
    }

    // Price difference functions
    public int get_price_differenece() {
        return price_difference;
    }

    public void set_price_difference() {
        price_difference = buy_price - sell_price;
    }

    // Quantity purchased functions
    public int get_quantity_purchased() {
        return quantity_purchased;
    }

    public void update_quantity_purchased(int newQuantityPurchased) {
        quantity_purchased = newQuantityPurchased;
    }

    // Total value calculations
    public void calculate_total_value() {
        total_value = quantity_purchased * buy_price;
    }

}
