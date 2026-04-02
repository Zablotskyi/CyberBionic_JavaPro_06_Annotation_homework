import java.lang.annotation.*;

/**
 * Теги для класу (можна ставити кілька разів).
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Tags.class)            //повторювана
public @interface Tag {
    String value();
}

/**
 * Контейнер для повторюваних @Tag.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Tags {
    Tag[] value();
}