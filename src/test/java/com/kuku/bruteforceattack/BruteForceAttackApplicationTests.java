package com.kuku.bruteforceattack;

import com.kuku.bruteforceattack.common.domain.PageInfo;
import com.kuku.bruteforceattack.components.host.domain.HostInfo;
import com.kuku.bruteforceattack.components.images.domain.Image;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(properties = {
		"jdbc.url=jdbc:hsqldb:mem:testdb;DB_CLOSE_DELAY=-1",
		"jdbc.username=sa",
		"jdbc.password=",
		"jdbc.poolSize.normal=5"
})
class BruteForceAttackApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void createsImageFromDateWithIndex() {
		HostInfo host = new HostInfo("example.com", "https://example.com/images/");
		Image image = Image.fromDateWithIndex(LocalDate.of(2024, 5, 7), host, 42);

		assertThat(image).isNotNull();
		assertThat(image.domain).isEqualTo("example.com");
		assertThat(image.fileName).isEqualTo("2024/05/07/IMG_0042.jpg");
		assertThat(image.thumbnail).isEqualTo("https://example.com/images/2024/05/07/IMG_0042.th.jpg");
		assertThat(image.fileUrl).isEqualTo("https://example.com/images/2024/05/07/IMG_0042.jpg");
	}

	@Test
	void clampsPageInfoBounds() {
		PageInfo pageInfo = new PageInfo(2, 50, "  query  ");

		assertThat(pageInfo.getPage()).isEqualTo(2);
		assertThat(pageInfo.getSize()).isEqualTo(50);
		assertThat(pageInfo.getSearchQuery()).isEqualTo("query");
	}

}
