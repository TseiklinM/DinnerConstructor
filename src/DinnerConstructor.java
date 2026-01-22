import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class DinnerConstructor {

    HashMap<String, ArrayList<String>> dinnersByType = new HashMap<>();
    Random random = new Random();

    //Добавляем компонент в подборку
    public void addNewDish(String dishType, String dishName) {
    ArrayList<String> dishesForType; //Переменная для списка блюд
        if (dinnersByType.containsKey(dishType)) { //Проверяем содержит ли хранилище такое блюдо
            dishesForType = dinnersByType.get(dishType);//Если есть используем существующий список
        } else {
            dishesForType = new ArrayList<>(); //Для нового типа блюд создаём пустой список компонентов.
            dinnersByType.put(dishType, dishesForType);
        }
        dishesForType.add(dishName); //независимо от того, новый это список или существующий - добавим в него конкретное блюдо
    }

    //Метод для генерирования вариантов комбинации блюд
    public ArrayList<String> generateCombos(int comboNumber,  ArrayList<String> dishTypes) {
    ArrayList<String> combos = new ArrayList<>(); //Пустой список для хранения получившихся комбинаций блюд
        for (int i = 0; i <= comboNumber; i++) {
            ArrayList<String> combo = generateOneCombos(dishTypes); //одна комбинация блюд генерируется в отдельном методе
            combos.add(combo.toString());
        }
        return combos;
    }

    //Метод для проверки дубликатов блюд
    public boolean checkType(String type) {
        for (String existingType : dinnersByType.keySet()) {
            if (existingType.equals(type)) {
                return true;
            }
        }
        return false;
    }

    //Метод для генерирования одной комбинации блюд
    private ArrayList<String> generateOneCombos(ArrayList<String> dishTypes) {
        ArrayList<String> selectedDishes = new ArrayList<>();
        for (String dishType: dishTypes) {
            ArrayList<String> availableDishes = dinnersByType.get(dishType);
            String selectedDish = getRandomDish(availableDishes);
            selectedDishes.add(selectedDish);
        }
        return selectedDishes;
    }

    //Метод произвольного подбора блюд по индексу
    private String getRandomDish(ArrayList<String> availableDishes) {
        int numberOfDishesForType = availableDishes.size();
        int dishIndex = random.nextInt(numberOfDishesForType);
        return availableDishes.get(dishIndex);
    }
}
