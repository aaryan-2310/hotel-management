package com.hotel.hotelmanagement.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@TestPropertySource(properties = "spring.flyway.enabled=false")
class GuestRepositoryTest {

  @Autowired private GuestRepository repository;

  @Test
  void repositoryLoads_andIsEmptyInitially() {
    assertThat(repository.count()).isZero();
  }
}
