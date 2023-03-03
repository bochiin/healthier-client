package br.com.fatec.clienthealthier.model;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    public void testEqualsAndHashCode() {
        EqualsVerifier.forClass(User.class)
                .verify();
    }

}