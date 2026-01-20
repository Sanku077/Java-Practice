package com.bitsnbytes.product;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyAppConfig {

//    If we are using any third party class and we don't know if the class have @component annotation to use it
//    in our class so we can create the configuration class where we return the instance of that class manually using new keyword
//    using method of someting and then we can use that object as bean using @Bean annotation in whole code

    // @Bean - Without relying on Spring to automatically detect and create beans we can
//    1. Explicitly create and configure beans by writing methods annoted with @Bean inside a class annoted with @Configuration
//    2. Spring will automatically manage the lifecycle of these beans, inject them whenever needed, and handle dependencies between them

    // @Configuration - We define it over class telling Spring that this class contains that methods that define using the @Bean annotation.
//    Also ensure that each @Bean method is only called once and same bean instance is returned each time, which is important for managing
//    singelton beans

    @Bean
    public MyComponent myComponent(){
        return new MyComponent();
    }

}
