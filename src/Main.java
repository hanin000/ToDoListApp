import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);  // إنشاء الكائن scanner لقراءة المدخلات من المستخدم
        ArrayList<String> toDoList = new ArrayList<>();  // قائمة لتخزين المهام

        while (true) {  // تبدأ الحلقة المستمرة لعرض الخيارات
            System.out.println("\n--- قائمة المهام ---");
            System.out.println("1. إضافة مهمة");
            System.out.println("2. عرض المهام");
            System.out.println("3. حذف مهمة");
            System.out.println("4. إنهاء");
            System.out.print("اختر رقم العملية: ");

            int choice = scanner.nextInt();  // قراءة الرقم المدخل من المستخدم
            scanner.nextLine();  // لاستهلاك محرف السطر الجديد المتبقي بعد قراءة الرقم

            switch (choice) {
                case 1:
                    // إضافة مهمة جديدة
                    System.out.print("أدخل المهمة: ");
                    String task = scanner.nextLine();  // قراءة المهمة المدخلة من المستخدم
                    toDoList.add(task);  // إضافة المهمة إلى القائمة
                    System.out.println("تم إضافة المهمة بنجاح.");
                    break;

                case 2:
                    // عرض قائمة المهام
                    if (toDoList.isEmpty()) {
                        System.out.println("لا توجد مهام.");
                    } else {
                        System.out.println("\nقائمة المهام:");
                        for (int i = 0; i < toDoList.size(); i++) {
                            System.out.println((i + 1) + ". " + toDoList.get(i));  // عرض المهام مع ترقيمها
                        }
                    }
                    break;

                case 3:
                    // حذف مهمة
                    System.out.print("أدخل رقم المهمة لحذفها: ");
                    int taskNumber = scanner.nextInt();  // قراءة رقم المهمة المدخل من المستخدم
                    if (taskNumber > 0 && taskNumber <= toDoList.size()) {
                        toDoList.remove(taskNumber - 1);  // حذف المهمة باستخدام الرقم المدخل
                        System.out.println("تم حذف المهمة بنجاح.");
                    } else {
                        System.out.println("رقم المهمة غير صالح.");
                    }
                    break;

                case 4:
                    // إنهاء البرنامج
                    System.out.println("تم إنهاء البرنامج.");
                    scanner.close();  // إغلاق scanner بعد الانتهاء من البرنامج
                    return;  // الخروج من الدالة main وبالتالي إنهاء البرنامج

                default:
                    // إذا اختار المستخدم رقمًا غير صالح
                    System.out.println("اختيار غير صالح. حاول مرة أخرى.");
            }
        }
    }
}
