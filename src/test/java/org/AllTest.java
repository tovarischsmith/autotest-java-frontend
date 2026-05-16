package org;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.Consts.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AllTest extends BaseTest {

    private static final String DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_1 = "//div[@class='ProductTitlePrice__title']/h1";
    private static final String DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_2 = "//div[@class='ProductTitlePrice__title']/h1";
    private static final String DIV_HAMBURGER_MENU_BURGER = "div.hamburger-menu.burger";
    private static final String SPAN_CLASS_MAIN_MENU = "//span[@class='mainmenu__kind' and text()='Парфюмерия']";
    private static final String A_CLASS_MAIN_MENU_LINK_SPAN = "//a[@class='mainmenu__link']/span";
    private static final String DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_3 = "//div[@class='ProductTitlePrice__title']/h1";

    /**
     * Тестом проверяем, что титул страницы актуальный
     * @throws InterruptedException
     */
    @Test
    public void checkTitle() throws InterruptedException {
        driver.get(BASE_URL);
        Thread.sleep(2000);//ждем когда страница откроется
        String actualTitle = driver.getTitle();
        assertEquals(LIME_TITLE, actualTitle, WRONG_TITLE_ERROR);
    }

    /**
     * Тестом проверяем как работает неявное ожидание, которое используется для ожидания поиска элементов.
     * Драйверу нужно время, чтобы найти элемент.
     * Такой тип ожидания тормозит тесты как правило.
     */
    @Test
    public void checkImplicitWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));//ждем загрузки страницы
        driver.get(PRODUCT_URL);
        WebElement title = driver.findElement(By.xpath(DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_1));
        assertEquals(PRODUCT_TITLE, title.getText());
    }

    /**
     * Тестом проверяем как работает явное ожидание, которое используется для ожидания поиска элементов.
     * Такой тип ожидания гибкий, но нужно настраивать для поиска отдельно. ExpectedConditions
     */
    @Test
    public void checkExplicitWait() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));//ждем загрузки страницы
        driver.get(PRODUCT_URL);
        //1
        wait.until(ExpectedConditions.titleContains(TITLE_DESCRIPTIONS));

        //2
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_2)));

        //находим элемент меню
        WebElement menuOpenButton = driver.findElement(By.cssSelector(DIV_HAMBURGER_MENU_BURGER));
        //открываем меню
        menuOpenButton.click();

        //ищем пока не найдется элемент меню по условию
        WebElement parfumMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(SPAN_CLASS_MAIN_MENU)));
        assertNotNull(parfumMenu);
        //переходим в подменю
        parfumMenu.click();

        //в подменю ищем ссылку на страницу
        WebElement menuLink = driver.findElement(By.xpath(A_CLASS_MAIN_MENU_LINK_SPAN));
        wait.until(ExpectedConditions.textToBePresentInElement(menuLink, LINK_TITLE));
    }

    /**
     * Тестом проверяем как работает гибкое ожидание, которое используется для ожидания поиска элементов.
     * Такой тип ожидания гибкий, имеет много конфигов. FluentWait
     */
    @Test
    public void checkFluentWait() {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))//ищем по 10 секунд
                .pollingEvery(Duration.ofMillis(200))//каждые 200 милисекунд повторно ищем
                .ignoring(NoSuchElementException.class);//игнорируем если не нашли элемент

        driver.get(PRODUCT_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(DIV_CLASS_PRODUCT_TITLE_PRICE_TITLE_H_3)));
    }
}
