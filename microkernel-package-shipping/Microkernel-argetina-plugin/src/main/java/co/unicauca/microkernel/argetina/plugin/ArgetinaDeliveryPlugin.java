/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package co.unicauca.microkernel.argetina.plugin;
import co.unicauca.microkernel.common.entities.Delivery;
import co.unicauca.microkernel.common.entities.Product;
import co.unicauca.microkernel.common.interfaces.IDeliveryPlugin;
public class ArgetinaDeliveryPlugin implements IDeliveryPlugin{

    @Override
    public double calculateCost(Delivery delivery) {
        Product product = delivery.getProduct();
        double distance = delivery.getDistance();
        double rateDistance = 1.1;
        double ratePerWeight = 2.1;
        if(distance > 500){
            double cost = ((distance * rateDistance) + (ratePerWeight * product.getWeight()));
            return cost;
        }else{ 
            double cost = distance * rateDistance;
            return cost;
        }
    }
}
