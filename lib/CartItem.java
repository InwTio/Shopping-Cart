package lib;
/**
 * ADT ที่เปลี่ยนแปลงได้ (Mutable) สำหรับเก็บข้อมูลสินค้า 1 รายการในตะกร้า
 */
public class CartItem {
    private final Product product;
     private int quantity;

     // Rep Invariant (RI)
     // - product is not null.
     // - quantity > 0
     //
     // Abstraction Function (AF)
     // - AF (product, quantity) = An item in a shopping cart.
     // With the specified 'quantity'

     /**
      *  ตรวจสอบ Rep Invariant เป็นจริงหรือไม่
      */
     void checkRep(){
        if(product==null){
            throw new RuntimeException("RI violated : product cannot be null.");
        }
        if(quantity <= 0){
             throw new RuntimeException("RI violated : quantity cannot be zero or below.");
        }
     }
 
     /**
      * สร้างรายการสินค้าในตะกร้า
      *  @param product อ็อบเจกต์สินค้า
      *  @param quantity จำนวนสินค้า ต้องการมากกว่า 0
      **/

      public CartItem(Product product,int quantity){
            this.product = product;
            this.quantity = quantity;
            checkRep();
      }

      /**
       * 
       * @return อ็อบเจกต์ product
       */

      public Product getProduct(){return product;}
      public int getQuantity(){return quantity;}

     public void increaseQuntity(int amount){
       if(amount>0){
         this.quantity += amount;
       }
       checkRep();
     }

}
