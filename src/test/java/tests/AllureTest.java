package tests;

import org.junit.jupiter.api.Test;
import steps.WebSteps;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;

public class AllureTest extends TestBase {
    WebSteps steps = new WebSteps();

    @Test
    void selenideTest() {

        open("https://github.com/");
        $(".header-search-button").click();
        $("#query-builder-test").setValue("kkaidd/HW_10_Allure-Reports").pressEnter();
        $("a[href=\"/kkaidd/HW_10_Allure-Reports\"]").click();
        $("#issues-tab").click();
        $("[data-tab-item='i1issues-tab']").shouldHave(text("Issues"));
    }

    @Test
    void lambdaTest() {

        step("Открываем главную страницу", () -> {
            open("https://github.com/");
        });
        step("Ищем репозиторий под названием " + REPOSITORY, () -> {
            $(".header-search-button").click();
            $("#query-builder-test").setValue("kkaidd/HW_10_Allure-Reports").pressEnter();
        });
        step("Нажимаем на ссылку найденного репозитория" + REPOSITORY, () -> {
            $("a[href=\"/kkaidd/HW_10_Allure-Reports\"]").click();
        });
        step("Нажимаем на вкладку Issues", () -> {
            $("#issues-tab").click();
        });
        step("Проверяем вкладку Issues", () -> {
            $("[data-tab-item='i1issues-tab']")
                    .shouldBe(visible)
                    .shouldHave(text("Issues"));
        });

    }

    @Test
    void stepTest() {
        steps.openMainPage(baseUrl);
        steps.searchRepository(REPOSITORY);
        steps.clickRepoLink();
        steps.clickIssuesTab();
        steps.checkTitle(TITLE);

    }
}