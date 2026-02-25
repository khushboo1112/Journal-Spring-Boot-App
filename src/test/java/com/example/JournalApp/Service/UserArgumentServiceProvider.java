package com.example.JournalApp.Service;

import com.example.JournalApp.Entity.UserEntity;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;

import java.util.stream.Stream;



public class UserArgumentServiceProvider  implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(

                Arguments.of((UserEntity)User.builder().username("shyam").password("shyam").build()),
                Arguments.of((UserEntity) User.builder().username("siya").password("siya").build())

        );
    }

}
