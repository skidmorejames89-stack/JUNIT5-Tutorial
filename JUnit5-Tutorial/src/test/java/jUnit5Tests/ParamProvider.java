package jUnit5Tests;

import listeners.Listener;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.params.provider.Arguments.arguments;

@ExtendWith(Listener.class)
public class ParamProvider {
    static Stream<Arguments> sourceStream_StringDouble(){
        //processing done here
        return Stream.of(arguments("apple", 8.9),arguments("pear", 1.9));
    }
}
