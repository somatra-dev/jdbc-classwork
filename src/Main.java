import config.DataSourceConfig;
import domain.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;
import util.InputUtil;
import view.View;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataSourceConfig.init();
        ProductService productService = new ProductServiceImpl();

        while (true) {
            View.printMenu();
            int choice = InputUtil.getInteger("Enter your choice: ");
            switch (choice) {
                case 0 -> System.exit(0);
                case 1 -> {
                    View.printHeader("Result");
                    List<Product> products = productService.getAllProducts();
                    if (products.isEmpty()) {
                        System.out.println("There are no products in the database.");
                        return;
                    }
                    View.printProductList(products);
                }
                case 2 -> {}
                case 3 -> {
                    View.printHeader("Create a new product");
                    String code = InputUtil.getText("Enter code: ");

                    String name = InputUtil.getText("Enter name: ");

                    BigDecimal price = BigDecimal.valueOf(InputUtil.getDouble("Enter price: "));

                    Integer qty = InputUtil.getInteger("Enter quantity: ");

                    try{
                        productService.createProduct(code, name, price, qty);
                        System.out.println("Product successfully created.");
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }

                }
                default -> System.out.println("Wrong choice, please try again!");
            }
        }


    }
}
