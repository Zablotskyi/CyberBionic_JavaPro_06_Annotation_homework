import java.lang.annotation.*;

/**
 * Роль класу в системі.
 */
@Inherited                          //успадковується нащадками
@Documented                         //потрапляє в JavaDoc
@Retention(RetentionPolicy.RUNTIME) //доступна через reflection під час виконання
@Target(ElementType.TYPE)           //можна ставити тільки на класи
public @interface Role {
    String value();
}