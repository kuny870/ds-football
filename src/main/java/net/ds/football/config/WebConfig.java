package net.ds.football.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${Globals.fileStorePath}")
    private String filepath;
    @Value("${Globals.fileStoreUriPath}")
    private String filepathuri;
    @Value("${Globals.domain.full}")
    private String serviceUrl;


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(filepathuri + "/**")
                .addResourceLocations("file:///" + filepath + "/")
                .setCachePeriod(0);
    }

}
