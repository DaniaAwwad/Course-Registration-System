# Manual Testing Report – Course Registration System

## Overview
تم تنفيذ الاختبارات اليدوية (Manual Testing) للنظام عبر واجهة سطر الأوامر (`main.Main`) للتحقق من سيناريوهات التسجيل، السعة القصوى، المتطلبات السابقة، وحذف المساقات دون إجراء أي تعديل على كود النظام.

## Test Results

| Test Case | Steps | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| **TC01** | 1. إضافة الطالب `Sara Ahmad Omar` (`20231002`) عبر الخيار `5`.<br>2. إضافة المساق `SE305 - Software Testing` بسعة `5` مقاعد عبر الخيار `7`.<br>3. تسجيل الطالب في `SE305` عبر الخيار `2` ثم التحقق من الجدول عبر الخيار `4`. | نجاح التسجيل وتقليل المقاعد المتاحة وإضافة المساق إلى جدول الطالب | ظهرت رسالة `Success: Registered in SE305 - Software Testing`، وأُضيف المساق إلى جدول الطالب (`Total Registered Credit Hours: 3/18`) وانخفضت المقاعد المتاحة من `5/5` إلى `4/5`. | Pass |
| **TC02** | 1. تسجيل الطالب `Sara Ahmad Omar` في المساق `DB201` (سعته `1/1`) ليصبح ممتلئًا (`0/1`).<br>2. التبديل إلى الطالب `Dania` (`20231001`) عبر الخيار `6`.<br>3. محاولة تسجيل `Dania` في المساق `DB201` عبر الخيار `2`. | رفض التسجيل في المساق الممتلئ | منع النظام التسجيل تلقائيًا عبر إخفاء المساق الممتلئ `DB201` من قائمة `Available Courses`، وعند محاولة إدخال رقمه خارج القائمة ظهرت رسالة `Invalid course number.` | Pass |
| **TC03** | 1. إضافة المساق `SE401 - Software Quality` بمتطلب سابق `SE301` عبر الخيار `7`.<br>2. محاولة تسجيل الطالب `Sara Ahmad Omar` (غير المنجز لـ `SE301`) في `SE401` عبر الخيار `2`. | رفض التسجيل لعدم استيفاء المتطلب السابق | رفض النظام التسجيل وأظهر الرسالة: `Error: Missing prerequisite (SE301) for SE401`. | Pass |
| **TC04** | 1. اختيار الطالب `Sara Ahmad Omar` المسجل في `DB201` (`Seats: 0/1`).<br>2. تنفيذ حذف المساق `DB201` عبر الخيار `3`.<br>3. عرض المساقات المتاحة عبر الخيار `1` للتحقق من استعادة المقعد. | حذف المساق واستعادة المقعد المتاح | ظهرت رسالة `Success: Dropped DB201`، وعاد المساق `DB201` للظهور في قائمة `Available Courses` بمقعد متاح (`Seats: 1/1`). | Pass |
| **TC05** | 1. اختيار الطالب `Sara Ahmad Omar` (المسجل فقط في المساق رقم `1: SE305`).<br>2. فتح خيار الحذف `3` ومحاولة حذف مساق غير مسجل (إدخال الرقم `2` الخاص بالمساق المحذوف سابقًا). | رفض عملية الحذف والتعامل مع المحاولة بشكل صحيح | عرض النظام قائمة المساقات المسجّلة فقط (مما يمنع اختيار أي مساق غير مسجل)، وعند إدخال رقم خارج القائمة (`2`) رفض العملية وأظهر الرسالة: `Invalid course number.` | Pass |

## Evidence Screenshots

### TC01 – Successful Registration
![TC01 Successful Registration](../screenshots/27-manual-successful-registration.png)

### TC02 – Full Course Rejection
![TC02 Full Course Rejection](../screenshots/28-manual-full-course-rejection.png)

### TC03 – Prerequisite Validation
![TC03 Prerequisite Validation](../screenshots/29-manual-prerequisite-validation.png)

### TC04 – Drop Registered Course
![TC04 Drop Registered Course](../screenshots/30-manual-drop-course.png)

### TC05 – Drop Unregistered Course
![TC05 Drop Unregistered Course](../screenshots/31-manual-invalid-drop.png)