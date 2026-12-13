# Integration Guide

## 1. Source project প্রয়োজন
Android Studio project-এর সম্পূর্ণ ZIP দিন, বিশেষ করে:
- `settings.gradle` / `settings.gradle.kts`
- root ও app-level `build.gradle` / `.kts`
- `app/src/main/`
- `AndroidManifest.xml`
- native source থাকলে `app/src/main/cpp/`

APK-টি একা দিয়ে original source project পুনর্গঠন নিশ্চিত করা যায় না।

## 2. Package name
এই kit-এর উদাহরণ package:
`com.example.fakecam.entitlement`

আপনার app-এর package অনুযায়ী Kotlin ফাইলের package declaration বদলান।

## 3. Entitlement policy
`FreeEditionPolicy.kt`-এ `FREE_FEATURES`-এ শুধু আপনার অনুমোদিত free features রাখুন। উদাহরণ হিসেবে CAMERA_PREVIEW, BASIC_CAPTURE, BASIC_SETTINGS রাখা হয়েছে। আপনার অ্যাপের বাস্তব feature identifiers দিয়ে বদলান।

## 4. UI integration
Subscription screen-এ:
- Free user-কে Free Edition label দেখান।
- Free feature ব্যবহারকারীর কাছে Upgrade CTA ঐচ্ছিকভাবে দেখান।
- Premium-only feature থাকলে সঠিক product entitlement বা backend authorization যাচাই করুন।
- Purchase restore ও account state UI-তে আগের মতো রাখুন।

## 5. Persistence এবং security
`EntitlementRepository` উদাহরণটি local preference store ব্যবহার করে demo state রাখে। এটি payment receipt যাচাই বা নিরাপদ server entitlement-এর বিকল্প নয়। Production app-এ entitlement-এর authoritative source আপনার backend/Google Play Billing flow হওয়া উচিত।

## 6. Build & sign
আপনার মূল project-এর existing signing configuration ব্যবহার করুন। Debug build দিয়ে আগে পরীক্ষা করুন; production release-এর আগে নিজের release keystore দিয়ে sign করুন।
