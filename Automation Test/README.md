# AwesomeQA Final Project

Selenium Java + TestNG + Maven + Page Object Model

## التشغيل
1. IntelliJ: **File → Open** واختار الفولدر اللي فيه `pom.xml`، ثم **Trust Project**.
2. **File → Project Structure → Project → SDK**: أي JDK 17 أو أحدث.
3. من نافذة **Maven** على اليمين: **Reload All Maven Projects** (محتاج إنترنت).
4. كليك يمين على `testng.xml` ثم **Run**.
5. التقرير: `reports/ExtentReport.html` (افتحه في المتصفح).

## مين عمل إيه
| القسم في TestPages | صاحبه | المطلوب | الإضافي | عدد الـ tests |
|---|---|---|---|---|
| Mostafa | مصطفى | 1، 2، 3 | تسجيل غلط، دخول غلط، تغيير الباسورد، اشتراك/إلغاء النشرة، Contact Us، تعديل الحساب | 10 |
| Ibra | Ibra | 4، 5، 6 | روابط الـ footer، Site Map، Brands، اللوجو | 7 |
| Mohamed | محمد | 10، 11، 12 | حذف من المقارنة، تعديل الكمية، حذف من السلة، checkout بدون الموافقة على الشروط | 7 |
| El-Atrebi | الأتربي | - | كوبون غلط، Gift Certificate غلط، تقدير الشحن، review غلط، review صحيح | 5 |

المجموع 29 test: 9 من المطلوب (TC1 فيها حالتين وكمان TC2) و20 إضافي.

**ناقص:** TC7 (hover categories) و TC8 (select categories) و TC9 (wishlist).

## التعديلات اللي حصلت وقت الدمج
1. كل الصفحات في package `Pages` وكل الـ tests في `Tests`.
2. ملفات الأتربي اتنقلت من `src/main/java/com/awesomeqa` لـ `src/test/java` واتغيّر الـ package والـ imports بس.
3. الأربع ملفات tests اتجمعوا في `Tests/TestPages.java`، متقسمين بأسماء أصحابهم، بـ setup واحد.
4. عند مصطفى: `AddToWishList` كانت بتعدّل الحساب مش wishlist، فاتسمّت `EditAccount`.
5. عند محمد: اتشال سطر مسار `chromedriver.exe` الثابت (كان هيفشل على جهاز تاني). Selenium بينزّل الـ driver لوحده.
6. ملفات محمد `M1`..`M4` مكررة من `MO01`..`MO04` ومش مستخدمة. اتنقلت لـ `_unused_duplicates` ومتمسحتش.
7. `pom.xml` واحد (Java 17، Selenium 4.54.0، TestNG 7.12.0).
8. إضافة جديدة: Extent Report (`ExtentReportListener.java`) لأنه من متطلبات المشروع.

## ملاحظات للمناقشة
- tests مصطفى معتمدة على حساب موجود فعلًا، وإيميله وباسورده مكتوبين في الكود. متشاركوش الكود علنًا، والباسورد ده ميكونش مستخدم في أي مكان تاني.
- المشروع اتعمله compile ومفيش أخطاء syntax. التشغيل الفعلي محتاج Chrome وإنترنت.

## ترتيب الكود
- **كل صفحة** في `Pages` بتورث `BasePage` وماشية بالترتيب: Variables ← Constructor ← Locators ← Actions & Getters (الجزء اللي الصفحة مش محتاجاه بيتشال).
- **الصفحات** فيها locators و actions بس، وكل الـ `Assert` في `TestPages`.
- **TestPages** بالترتيب: Variables ← Pages ← Setup & Teardown ← Test Cases ← Helpers.
- **كل test**: 1. Open ← 2. Action ← 3. Verify.
