package lib;
public final class Product {
    private final String productId;
    private final String productName;
    private final Double price;
    
   // Rap Invarient (RI)
   // - productId and productName are not null or blank.
   // - price >= 0.
   //
   // Abstraction Function (AF)
   // - AF(productId, productName, price) = A product with the gi

   /**
    * ตรวจสอบว่า Rep Invariant เป็นจริงหรือไม่
    */
   private void checkRep(){
      if(productId == null || productId.isBlank()){
         throw new RuntimeException("RI violated : productId");
      }
      if(productName == null || productName.isBlank()){
         throw new RuntimeException("RI violated : productName");
      }
      if(price < 0){
         throw new RuntimeException("RI violated : price");
      }
   }

   /**
    * สร้างอ็อบเจกต์ Product
    * @param productId รหัสสินค้า ห้ามเป็นคำว่าง
    * @param productName ชื่อสินค้าห้ามเป็นคำว่าง
    * @param price ราคาต้องไม่ติดลบ
    * @throws IllegalArgumentException หากคุณสมบัติ
    */

   public Product(String productId, String productName, Double price){
    this.productId = productId;
    this.productName = productName;
    this.price = price;
    checkRep(); //ตรวจสอบความถูกต้องทุกคร้งที่สร้าง
   }

   /**
    * @return รหัสสินค้า
    */

   public String getProductId(){
    return this.productId;
   }

    /**
    * @return ชื่อสินค้า
    */

 public String getProductName(){
    return this.productName;
   }

   /**
    * @return ราคาสินค้า
    */

 public Double getProductPrice(){
    return this.price;
   }
}