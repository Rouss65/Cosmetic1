import java.util.ArrayList;
public class name Cosmetic

    String category; // категория/цена

    Cosmetic(String name, String brand, double price, String category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    void apply() {  // как применять
        System.out.println("Using cosmetic product");
    }

    void discount() {  // скидка 10%, если цена больше 1000
        if (price > 1000) price = price * 0.9;
    }

    public String toString() {  // вывод информации
        return brand + " " + name + " (" + category + ") " + price + " сом";
    }
}

class Cream extends Cosmetic {
    Cream(String n, String b, double p, String c) { super(n, b, p, c); }
    void apply() { System.out.println("Putting cream on face"); }
}

class Lipstick extends Cosmetic {
    Lipstick(String n, String b, double p, String c) { super(n, b, p, c); }
    void apply() { System.out.println("Applying lipstick"); }
}

class Perfume extends Cosmetic {
    Perfume(String n, String b, double p, String c) { super(n, b, p, c); }
    void apply() { System.out.println("Spray perfume"); }
}

class BeautyShop {
    ArrayList<Cosmetic> items = new ArrayList<>();
    void add(Cosmetic c) { c.discount(); items.add(c); }

    void showAll() {
        System.out.println("All cosmetics:");
        for(Cosmetic c : items) System.out.println(c);
    }

    void filterBrand(String b) {
        System.out.println("Brand: " + b);
        for(Cosmetic c : items) if(c.brand.equalsIgnoreCase(b)) System.out.println(c);
    }

    void filterCategory(String cat) {
        System.out.println("Category: " + cat);
        for(Cosmetic c : items) if(c.category.equalsIgnoreCase(cat)) System.out.println(c);
    }
}

public class Main {
    public static void main(String[] args) {
        BeautyShop shop = new BeautyShop();

        // добавляем косметику
        shop.add(new Cream("Hydra", "Loreal", 1500, "Cream"));
        shop.add(new Lipstick("RedVelvet", "Maybelline", 850, "Lipstick"));
        shop.add(new Perfume("No5", "Chanel", 2000, "Perfume"));

        // показываем всё
        shop.showAll();
        System.out.println();

        // фильтр по бренду
        shop.filterBrand("Chanel");
        System.out.println();

        // фильтр по категории
        shop.filterCategory("Lipstick");
    }
}