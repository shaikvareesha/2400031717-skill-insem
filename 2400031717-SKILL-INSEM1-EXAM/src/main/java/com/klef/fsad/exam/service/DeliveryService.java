package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;

public interface DeliveryService 
{
    public Delivery addDelivery(Delivery delivery);
    public String deleteDelivery(int id);
}