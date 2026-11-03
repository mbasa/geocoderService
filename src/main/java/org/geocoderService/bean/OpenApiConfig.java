/**
 * パッケージ名：org.geocoderService.bean
 * ファイル名  ：OpenApiConfig.java
 * 
 * @author mbasa
 * @since Apr 28, 2021
 */
package org.geocoderService.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

/**
 * 説明：
 *
 */
@Configuration
public class OpenApiConfig {

    /**
     * コンストラクタ
     *
     */
    public OpenApiConfig() {
    }

    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info()
                        .title("geocoderService")
                        .description("pgGeocoder Web Service")
                        .version("v0.1")
                        .license(new License()
                                .name("GNU GENERAL PUBLIC LICENSE")
                                .url("https://www.gnu.org/licenses/gpl-3.0.en.html")));
    }

}
