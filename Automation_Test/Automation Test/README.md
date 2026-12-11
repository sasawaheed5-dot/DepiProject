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
| Mohamed | محمد | 10، 11، 12 | حذف من المقارنة، تعديل الكمية، حذف من السلة، checkout بدون الموافقة على الشروط | 5 |
| El-Atrebi | الأتربي | - | كوبون غلط، Gift Certificate غلط، تقدير الشحن، review غلط، review صحيح | 5 |
| Mazen | ماذن | 7، 8، 9 | Breadcrumb، حالة توفر المنتج، صورة المنتج، المنتجات المرتبطة | 7 |

المجموع 34 test.

**ملفات ماذن (Pages):** `TC07HoverCategories` و `TC08SelectCategories` و `TC09Wishlist` و `MZ01BreadcrumbNavigation` و `MZ02ProductAvailability` و `MZ03ProductImage` و `MZ04RelatedProducts`. الـ tests بتاعته في آخر `TestPages` (priority 28 → 34) وبيستخدم حسابه الخاص (`MAZEN_EMAIL` / `MAZEN_PASSWORD`).

## التعديلات اللي حصلت وقت الدمج
1. كل الصفحات في package `Pages` وكل الـ tests في `Tests`.
2. ملفات الأتربي اتنقلت من `src/main/java/com/awesomeqa` لـ `src/test/java` واتغيّر الـ package والـ imports بس.
3. الأربع ملفات tests اتجمعوا في `Tests/TestPages.java`، متقسمين بأسماء أصحابهم، بـ setup واحد.
4. عند مصطفى: `AddToWishList` كانت بتعدّل الحساب مش wishlist، فاتسمّت `EditAccount`.
5. عند محمد: اتشال سطر مسار `chromedriver.exe` الثابت (كان هيفشل على جهاز تاني). Selenium بينزّل الـ driver لوحده.
6. ملفات محمد `M1`..`M4` مكررة من `MO01`..`MO04` ومش مستخدمة. اتنقلت لـ `_unused_duplicates` ومتمسحتش.
7. `pom.xml` واحد (Java 17، Selenium 4.54.0، TestNG 7.12.0).
8. دمج ماذن: كانت 7 كلاسات tests مستقلة بـ `main` ومش TestNG، اتحولت لـ 7 صفحات POM (locators + actions بس) والـ Assert اتنقلت لـ `TestPages`. اتشال منها الـ `Thread.sleep` والتوقيتات الثابتة (كانت للعرض بس)، واتضاف `window().maximize()` في `setUp` لأن اختبار الـ hover محتاج شاشة كبيرة.
9. إزالة التكرار: `tc10` و `tc11` اتشالوا كـ tests لأن `mo01` بيكرر كل خطواتهم (إضافة للمقارنة / للسلة) ويزود عليها، فبقوا `mo01` يغطي TC-10 + MO-01 و `mo02` يغطي TC-11 + MO-02. كلاسات صفحاتهم (`TC10AddItemsToCompareList` و `TC11AddItemToCart`) لسه موجودة لأن صفحات MO بتورث منها.
10. إضافة جديدة: Extent Report (`ExtentReportListener.java`) لأنه من متطلبات المشروع.

## ملاحظات للمناقشة
- tests مصطفى معتمدة على حساب موجود فعلًا، وإيميله وباسورده مكتوبين في الكود. متشاركوش الكود علنًا، والباسورد ده ميكونش مستخدم في أي مكان تاني.
- المشروع اتعمله compile ومفيش أخطاء syntax. التشغيل الفعلي محتاج Chrome وإنترنت.

## ترتيب الكود
- **كل صفحة** في `Pages` بتورث `BasePage` وماشية بالترتيب: Variables ← Constructor ← Locators ← Actions & Getters (الجزء اللي الصفحة مش محتاجاه بيتشال).
- **الصفحات** فيها locators و actions بس، وكل الـ `Assert` في `TestPages`.
- **TestPages** بالترتيب: Variables ← Pages ← Setup & Teardown ← Test Cases ← Helpers.
- **كل test**: 1. Open ← 2. Action ← 3. Verify.
