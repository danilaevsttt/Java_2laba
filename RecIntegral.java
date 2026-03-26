package pkg23vvi1;

/**
 * Класс для хранения одной записи таблицы интегралов
 */
public class RecIntegral {
    private double lowerBound;   // Нижний порог
    private double upperBound;   // Верхний порог
    private double step;         // Шаг
    private String result;       // Результат вычисления
    
    // Конструктор
    public RecIntegral(double lowerBound, double upperBound, double step, String result) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.step = step;
        this.result = result;
    }
    
    // Геттеры
    public double getLowerBound() { return lowerBound; }
    public double getUpperBound() { return upperBound; }
    public double getStep() { return step; }
    public String getResult() { return result; }
    
    // Сеттеры
    public void setLowerBound(double lowerBound) { this.lowerBound = lowerBound; }
    public void setUpperBound(double upperBound) { this.upperBound = upperBound; }
    public void setStep(double step) { this.step = step; }
    public void setResult(String result) { this.result = result; }
    
    /**
     * Метод вычисления
     * Вычисляет ∫sin(x)dx на [lowerBound, upperBound] методом трапеций
     * @return результат в виде строки или сообщение об ошибке
     */
    public String compute() {
        double a = lowerBound;
        double b = upperBound;
        double h = step;
        
        // Проверка корректности данных
        if (h <= 0) return "Ошибка: шаг <= 0";
        if (a >= b) return "Ошибка: a >= b";
        
        try {
            int n = (int)((b - a) / h);
            if (n < 1) { n = 1; h = b - a; }
            
            double sum = 0;
            for (int i = 1; i < n; i++) {
                double x = a + i * h;
                sum += Math.sin(x);
            }
            
            double fa = Math.sin(a);
            double fb = Math.sin(b);
            double integral = (h / 2) * (fa + 2 * sum + fb);
            
            // Обработка остатка
            double lastFullX = a + n * h;
            double remainder = b - lastFullX;
            if (remainder > 1e-10) {
                double fLast = Math.sin(lastFullX);
                integral += (remainder / 2) * (fLast + fb);
            }
            
            return String.format("%.6f", integral);
        } catch (Exception e) {
            return "Ошибка вычисления";
        }
    }
    
    @Override
    public String toString() {
        return String.format("RecIntegral{a=%.3f, b=%.3f, h=%.3f, res=%s}", 
                           lowerBound, upperBound, step, result);
    }
}