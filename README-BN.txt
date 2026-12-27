DHUPKHOLA STRIKERS — FIREBASE ADMIN / VIEWER LOGIN UPDATE

এই ZIP-এ ওয়েবসাইটের লগইন সিস্টেম আপডেট করা হয়েছে।

LOGIN ROLE
1) Admin:
   - Firebase Authentication-এর Email/Password দিয়ে লগইন করতে হবে।
   - Firebase Console > Authentication > Users থেকে Admin নিজে নতুন Email/Password account যোগ করবেন।
   - এই পদ্ধতিতে লগইন করা account Admin Access পাবে।
   - Google বা Apple দিয়ে লগইন করলে একই email হলেও Viewer Access থাকবে।

2) Viewer:
   - যেকোনো Google account/Gmail দিয়ে Google Sign-in করলে Viewer Access।
   - Apple ID / iCloud account দিয়ে Apple Sign-in করলে Viewer Access।
   - Apple Sign-in মোবাইল (iPhone/iPad)-এ redirect flow ব্যবহার করে।

IMPORTANT FIREBASE SETTINGS (DEPLOY করার আগে)
A. Email/Password provider চালু করুন:
   Firebase Console > Authentication > Sign-in method > Email/Password > Enable.

B. Google provider চালু রাখুন:
   Firebase Console > Authentication > Sign-in method > Google > Enable.

C. Public sign-up বন্ধ করুন:
   Firebase Console > Authentication > Settings > User actions থেকে end-user account creation এবং deletion disable করুন।
   এতে সাধারণ visitor নিজে থেকে Email/Password account খুলতে পারবে না; Admin-কে Firebase Console-এর Users page থেকে account যোগ করতে হবে।
   Firebase-এর বর্তমান documentation অনুযায়ী user self-service বন্ধ করলে end-user account create/delete requests reject হয়।
   Link: https://firebase.google.com/docs/auth/users

D. Apple ID / iCloud Viewer Login চালু করুন:
   - Apple Sign-In সেটআপ করতে Apple Developer Program membership প্রয়োজন।
   - Apple Developer-এ ওয়েবসাইটের জন্য Service ID তৈরি করুন।
   - Return URL দিন:
     https://dhupkhola-strikers-c7715.firebaseapp.com/__/auth/handler
   - Firebase Console > Authentication > Sign-in method > Apple provider Enable করুন।
   - Service ID, Apple Team ID, Key ID এবং private key বসান।
   - iPhone/iPad-এ ব্যবহারকারীর Apple ID-তে 2-factor authentication চালু থাকতে হবে এবং Apple device-এ iCloud-এ signed in থাকতে হবে।
   Link: https://firebase.google.com/docs/auth/web/apple

E. Authorized domains:
   Firebase Console > Authentication > Settings > Authorized domains-এ ওয়েবসাইটের domain যোগ করুন।
   Default hosting domain: dhupkhola-strikers-c7715.web.app
   Firebase auth domain: dhupkhola-strikers-c7715.firebaseapp.com

F. Realtime Database Rules (খুব গুরুত্বপূর্ণ):
   database.rules.json ফাইলে এই ওয়েবসাইটের জন্য প্রস্তাবিত rules দেওয়া আছে।
   Firebase Console > Realtime Database > Rules-এ বর্তমান rules আগে backup করে নিন।
   তারপর teamFund path-এর জন্য database.rules.json-এর rules merge/apply করুন।
   এই rules:
     - সব signed-in Google / Apple / Email-Password users-কে data read করতে দেয়।
     - শুধু Email/Password provider দিয়ে signed-in users-কে data write করতে দেয়।
   যদি একই Realtime Database-এ অন্য app/path ব্যবহার হয়, তাহলে পুরো rules file replace করবেন না; existing rules-এর সঙ্গে teamFund block merge করবেন।
   Firebase Rules parent/root path থেকে permission inherit করে। তাই root বা parent path-এ আগে থেকে broad .write permission থাকলে সেটিও সরিয়ে/সংশোধন করতে হবে, নইলে Viewer-এর write বন্ধ হবে না।
   Rules পরিবর্তনের আগে বর্তমান rules backup রাখুন।

DEPLOY
   firebase deploy --only hosting --project dhupkhola-strikers-c7715

NOTE
- Firebase User ID এখানে Firebase Email/Password account-এর email address। Firebase-এর standard Email/Password sign-in-এ email এবং password লাগে; আলাদা username sign-in এই ওয়েবসাইটে যোগ করা হয়নি।
- এই ZIP থেকে Firebase Console-এর provider settings বা Apple Developer configuration স্বয়ংক্রিয়ভাবে পরিবর্তন করা যাবে না। উপরের settings একবার configure করতে হবে।
- Website source + Hosting config আছে; Firebase Realtime Database data export এই ZIP-এ নেই।

মোবাইল Viewer Login:
- Firebase Console > Authentication > Sign-in method থেকে Phone provider Enable করুন।
- Bangladesh (+880) সহ প্রয়োজনীয় দেশগুলোর SMS region allow করুন।
- Firebase Phone Auth-এর জন্য reCAPTCHA verification প্রয়োজন।
- Bangladesh নম্বর 01XXXXXXXXX লিখলে +8801XXXXXXXXX হিসেবে পাঠানো হবে।
- অন্য দেশের নম্বরের জন্য Country Code নির্বাচন করুন; Other country হলে + দিয়ে সম্পূর্ণ নম্বর লিখুন।
- Phone/SMS sign-in স্বয়ংক্রিয়ভাবে Viewer role পাবে; Email/Password sign-in Admin role পাবে।
- SMS quota, billing ও অনুমোদিত অঞ্চল Firebase project-এর সেটিংস অনুযায়ী প্রযোজ্য।

Login UI update: Google sign-in only for Viewer; SMS phone login removed from page. Admin label changed to Admin User ID/Email, yellow Admin explanation panel removed, and Admin password eye toggle added.
