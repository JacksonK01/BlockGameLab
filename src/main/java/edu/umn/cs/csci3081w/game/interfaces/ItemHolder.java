package edu.umn.cs.csci3081w.game.interfaces;

import edu.umn.cs.csci3081w.game.entity.ItemEntity;
import edu.umn.cs.csci3081w.game.item.Item;

import javax.annotation.Nullable;

//Could be expanded to be inventory based
public interface ItemHolder {
    void placeItemInHand(Item toHold);
    @Nullable
    Item itemBeingHeld();
    @Nullable
    ItemEntity dropHeldItem();
}
