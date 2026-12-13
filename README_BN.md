# FakeCam Free Edition – Source Integration Kit

এই ZIP-টি একটি **source-code integration kit**, তৈরি করা Free APK নয়।

## কেন এটি সরাসরি APK নয়
আপলোড করা `FakeCam-4.apk` একটি compiled Android package। APK-এর `classes.dex` এবং `.so` ফাইল compiled artifacts; এগুলো থেকে আসল Android Studio project, original Kotlin/Java source, Gradle configuration বা native C/C++ source নিশ্চিতভাবে পাওয়া যায় না।

তাই এই kit-এ একটি পরিষ্কার Free Edition entitlement implementation দেওয়া হয়েছে। এটি আপনার নিজের/অনুমোদিত source project-এ integrate করতে হবে। এটি কোনো third-party app-এর license check, signature verification, server entitlement বা paid feature access বাইপাস করে না।

## ফাইলসমূহ
- `app/src/main/java/com/example/fakecam/entitlement/Entitlement.kt` – entitlement model
- `FreeEditionPolicy.kt` – free-tier policy এবং feature access
- `EntitlementRepository.kt` – local entitlement state interface/implementation
- `SubscriptionUiState.kt` – UI-তে subscription badge/CTA নিয়ন্ত্রণ
- `FreeEditionViewModel.kt` – ViewModel integration example
- `INTEGRATION_GUIDE.md` – নিজের project-এ যুক্ত করার ধাপ
- `TEST_PLAN.md` – regression test checklist

## গুরুত্বপূর্ণ
`FreeEditionPolicy`-তে `FREE_FEATURES` উদাহরণ হিসেবে দেওয়া। কোন কোন feature ফ্রি থাকবে, তা আপনার product requirements অনুযায়ী নির্ধারণ করুন। Paid entitlement বা server-side verification ব্যবহার করলে সেটি আপনার backend ও product policy অনুযায়ী বজায় রাখুন।

## Build
এই kit একা APK build করে না। আপনার মূল Android Studio project-এ ফাইলগুলো কপি করে package name, dependencies, navigation এবং existing ViewModel-এর সঙ্গে integrate করতে হবে। তারপর Android Studio থেকে **Build > Build Bundle(s) / APK(s) > Build APK(s)** ব্যবহার করুন।
