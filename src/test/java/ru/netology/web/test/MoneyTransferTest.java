package ru.netology.web.test;


import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.page.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.netology.web.data.DataHelper.getAuthInfo;

class MoneyTransferTest {

    @Test
    void shouldTransferMoneyBetweenOwnCards() {
        var info = getAuthInfo();
        var verificationCode = DataHelper.getVerificationCodeFor(info);

        var loginPage = Selenide.open("http://localhost:9999", LoginPage.class);
        var verificationPage = loginPage.validlogin(info);
        var dashBoardPage = verificationPage.validVerification(verificationCode);

        var firstCard = DataHelper.getFirstCardInfo();
        var secondCard = DataHelper.getSecondCardInfo();

        var balanceBefore = dashBoardPage.getCardBalance(firstCard);
        dashBoardPage.selectCardToTransfer(firstCard)
                .makeTransfer(secondCard, 500);

        assertEquals(balanceBefore + 500, dashBoardPage.getCardBalance(firstCard));
    }

}
