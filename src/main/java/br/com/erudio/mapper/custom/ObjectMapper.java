package br.com.erudio.mapper.custom;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ObjectMapper {
    private static Mapper mapper = DozerBeanMapperBuilder.buildDefault();

    public <T,I> I parseObject(T origin, Class<I> destination ) {
         return mapper.map(origin,destination);
    }

    public <T,I> List<I> parseList(List<T> origin, Class<I> destination) {
        List<I> result = new ArrayList<>();

        for (T luf : origin) {
            result.add(parseObject(luf, destination));
        }

        return result;
    }
}
