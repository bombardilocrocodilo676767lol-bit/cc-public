package io.github.itzispyder.clickcrystals.mixininterfaces;

public interface AccessorMouse {

    void leftClick();

    void rightClick();

    void middleClick();

    void scroll(double amount);

    void clickCrystals$toggleLeft(boolean toggle);

    void clickCrystals$toggleRight(boolean toggle);

    void clickCrystals$toggleMiddle(boolean toggle);
}
