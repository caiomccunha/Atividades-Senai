package Application;

public class Products {
    private String nameProduct;
    private double price;
    private int stock;
    private int addStock;
    private int removeStock;

    public String getNameProduct(){
        return nameProduct;
    }
    public void setNameProduct(String nameProduct){
        this.nameProduct = nameProduct;
    }
    public double getPrice(){
        if (price < 0){
            System.out.println("Preço Inválido !! Insira um preço válido.");
        }
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getStock(){
        return stock;
    }
    public void setStock(){
        this.stock = 10;
    }
    public int getAddStock(){
        return stock += addStock;
    }
    public void setAddStock(int addStock){
        this.addStock = addStock;
    }
    public int getRemoveStock(){
        return stock -= removeStock;
    }
    public void setRemoveStock(int removeStock){
        this.removeStock = removeStock;
    }

}
