package lib;
import java.util.ArrayList;
import lib.Discount.DefaultPricingStrategy;
import lib.Discount.DiscountStrategy;

public class PricingService {
    private record  StrategyRules(String sku, DiscountStrategy strategy) {}

    private final ArrayList<StrategyRules> strategies = new ArrayList<>();

    private final DiscountStrategy defaultStrategy = new DefaultPricingStrategy();

    /**
     * ลงทะเบียนกลยุทธ์ส่วนลดสำหรับสินค้า SKU ที่กำหนด
     * หากมีโปรโมชันสำหรับ SKU นี้อยู่แล้ว จะถูกแทนที่ด้วยอันใหม่
     * @param sku รหัสสินค้าที่ต้องการผูกโปรโมชัน
     * @param strategy กลยุทธ์ส่วนลดที่จะใช้
     */
    public void addStrategy(String sku, DiscountStrategy strategy){
        StrategyRules ruleToRemove = null;
        for(StrategyRules rule : strategies){
            if(rule.sku().equals(sku)){
                ruleToRemove = rule;
                break;
            }
        }
        if(ruleToRemove!=null){
            strategies.remove(ruleToRemove);
        }
        strategies.add(new StrategyRules(sku, strategy));
    }

    /**
     * คำนวณราคาสุทธิของสินค้า 1 รายการโดยใช้กลยุทธ์ที่เหมาะสม
     * @param item รายการสินค้าที่ต้องการคำนวณราคา
     * @return ราคาสุทธิหลังหักส่วนลด
     */
    public double calculateItemPrice(CartItem item){
        String sku = item.getProduct().getProductId();
        for(StrategyRules rule : strategies){
            if(rule.sku().equals(sku)){
                return rule.strategy().calculatePrice(item);
            }
        }
        return defaultStrategy.calculatePrice(item);
    }
}
