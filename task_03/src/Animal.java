@Role("BASE-ANIMAL")        //успадкується класом Cat
@Tag("living")
@Tag("creature")
class Animal {
}

class Cat extends Animal {  //Role буде видно і тут через @Inherited
}