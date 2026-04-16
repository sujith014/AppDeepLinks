# AppDeepLinks

A demonstration project for handling Android Deep Links and Firebase Notifications (Push & In-App) using Jetpack Compose and Navigation.

## 🚀 How to Enable Deep Links (Manual Verification)

Because this app uses a test domain (`appdeeplinks.com`) that isn't verified via `assetlinks.json`, Android 12+ will open links in the browser by default. To test the app navigation, follow these steps:

1.  Long-press the app icon on your device and tap **App Info** (or go to **Settings > Apps > AppDeepLinks**).
2.  Tap on **Open by default**.
3.  Tap **Add link**.
4.  Check the box for `appdeeplinks.com`.
5.  Tap **Add**.

Now, clicking any of the supported links (e.g., from Notepad) will open the app directly.

---

## 🔗 Supported Deep Links

The app supports the following navigation routes:

| Route | URL Pattern | Navigation Target |
| :--- | :--- | :--- |
| **Home** | `https://appdeeplinks.com/home` | Home Screen |
| **Product** | `https://appdeeplinks.com/product/{id}` | Product Details Screen (e.g., `/product/101`) |
| **Profile** | `https://appdeeplinks.com/profile` | Profile Screen |
| **Offer** | `https://appdeeplinks.com/offer` | Offer Screen |

---

## 🔥 Firebase Integration & Notifications

### 1. Linking Firebase
1.  Go to the [Firebase Console](https://console.firebase.google.com/).
2.  Add a new project and register your Android app with package name: `com.sujith.appdeeplinks`.
3.  Download `google-services.json` and place it in the `app/` directory.
4.  Ensure the Google Services plugin is applied in your `build.gradle` files.

---

### 2. Send Push Notifications (with Navigation)
To send a notification from the Firebase Console that navigates to a specific screen:

1.  Navigate to **Messaging** in the Firebase Console.
2.  Create a **New Campaign** > **Notifications**.
3.  Fill in the Notification Title and Text.
4.  Go to **Step 5: Additional options**.
5.  In the **Custom data** section, add:
    *   **Key:** `deep_link`
    *   **Value:** One of the supported URLs (e.g., `https://appdeeplinks.com/product/101`)
6.  Send the message. When tapped, the app will intercept this key and navigate automatically.

---

### 3. Send In-App Messages (Foreground Popups)
To send a popup that appears while the user is inside the app:

1.  Navigate to **Messaging** in the Firebase Console.
2.  Create a **New Campaign** > **Firebase In-App Messaging**.
3.  Choose your layout (Modal, Card, etc.).
4.  Under the **Button** configuration:
    *   **Button text:** "View Product" (or your choice).
    *   **Button action:** Paste your deep link URL directly (e.g., `https://appdeeplinks.com/product/102`).
5.  Publish the campaign. When the user taps the button in the popup, the app will navigate to the screen defined in the URL.

---

## 🛠 Testing via ADB
You can also test these links via the terminal:

```bash
# Test Home
adb shell am start -W -a android.intent.action.VIEW -d "https://appdeeplinks.com/home" com.sujith.appdeeplinks

# Test Product
adb shell am start -W -a android.intent.action.VIEW -d "https://appdeeplinks.com/product/101" com.sujith.appdeeplinks
```
