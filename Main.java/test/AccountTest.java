import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public  class AccountTest {

    @Test

    public void testThatWhenAccountisCreatedBalanceIsZero() {
        // Given
        AccountCreation tololaBank = new AccountCreation();
        assertEquals(0, tololaBank.deposit());
        // when

        // check
    }


    @Test

    public void testThatWhenIDeposit5k_IGetBalanceOf5k() {
        // Given
        AccountCreation tololaBank =
                ;
        // when
        int amount = 5_000;
        // check
        assertEquals(5_000, tololaBank.showBalance(amount));


    }

}

