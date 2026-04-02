//Завдання 3
//Створіть кілька класів, один клас успадковує інший і використовує інструкцію Inherited. Крім цього, спробуйте ще в
//проекті використовувати 5 різних інструкцій.
public class Main {
    public static void main(String[] args) {
        printInfo(Animal.class);
        printInfo(Cat.class);
        printInfo(OldClass.class);
    }

    private static void printInfo(Class<?> infoClass) {
        System.out.println("\n=== " + infoClass.getSimpleName() + " ===");

        // @Role (успадковується)
        Role role = infoClass.getAnnotation(Role.class);
        System.out.println("Role: " + (role != null ? role.value() : "(none)"));

        // @Tag (repeatable)
        Tag[] tags = infoClass.getAnnotationsByType(Tag.class);
        if (tags.length == 0) {
            System.out.println("Tags: (none)");
        } else {
            System.out.print("Tags: ");
            for (int i = 0; i < tags.length; i++) {
                System.out.print(tags[i].value());
                if (i < tags.length - 1) System.out.print(", ");
            }
            System.out.println();
        }

        // @Deprecated
        System.out.println("Deprecated: " + (infoClass.isAnnotationPresent(Deprecated.class) ? "yes" : "no"));
    }
}