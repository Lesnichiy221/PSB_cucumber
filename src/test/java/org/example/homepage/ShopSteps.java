package org.example.homepage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Driver;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

/*
Класс содержащий шаги для взаимодействия и проверок с страницей Shop
 */
public class ShopSteps {

    ChromeDriver chrome = Driver.getDriver().chrome;

    @Then("Я нахожусь на главной странице сайта")
    public void openMainTab()
    {
        chrome.findElement(By.xpath("//h1[text() = \"Gear for Modern Feline Warriors\" ]")).isDisplayed();
    }

    @When("Я нажимаю на кнопку \"Shop\"")
    public void openShopTab() {
        chrome.findElement(By.xpath("//div[text()='Shop']")).click();
    }

    @When("Я выбираю первый товар из списка")
    public void openFirstGoodsCard(){
        chrome.findElement(By.xpath("//a[@class='product-card w-inline-block'][1]")).click();
    }

    @When("Я нажимаю кнопку \"Add to Bag\"")
    public void addToBagClick(){
        chrome.findElement(By.xpath("//input[@class='w-commerce-commerceaddtocartbutton add-to-cart-button']")).click();
    }

    @When("Я выбираю первый размер")
    public void chooseFirstSize(){
        chrome.findElement(By.xpath("//div[@class='w-commerce-commerceaddtocartoptionpill product-option'][1]")).click();
    }

    @Then("Всплывающее окно корзины должно отобразить выбранный товар")
    public void goodAddToCartModalMessage(){
        chrome.findElement(By.xpath("//a[text()='Continue to Checkout']")).isDisplayed();
    }

    @When("Я нажимаю на ссылку \"About\" в верхнем меню")
    public void clickOnPageAbout(){
        chrome.findElement(By.xpath("//div[text()='About']")).click();
    }

    @Then("Я должен попасть на страницу с заголовком \"About\"")
    public void pageAboutIsdisplayed(){
        String pageIsDisplayed = chrome.findElement(By.xpath("//h1[text() = \"Cat-approved gear for every mission\" ]")).getText();
        Assertions.assertEquals("cat-approved gear for every mission", pageIsDisplayed.toLowerCase());
    }

    /*
    Проверяет что title (текст в вкладке) содержит строку Shop
     */
    @Then("check shop title")
    public void checkShopTitle() {
        Assertions.assertEquals("Shop", chrome.getTitle());
    }

}
