package com.hncu.onlineteach.config;

import com.hncu.onlineteach.tools.MediaTools;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyToolsConfig {

    @Bean
    public MediaTools getMediaTools() {
        return  new MediaTools();
    }


}
