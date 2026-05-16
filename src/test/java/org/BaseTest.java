package org;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

abstract class BaseTest {
    protected WebDriver driver;//один из главных классов selenium

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver(); //создание экземпляра драйвера
        driver.manage().window().maximize(); //окно разворачивается на полный экран
    }

    @AfterEach
    public void tearDown() {
        driver.quit();//закрытие браузера по завершению тестов
    }
}