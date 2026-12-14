# Chrome Accessibility Demo

A small Android Java demo that fills `Hello World` in the deliberately marked test field on focus in Chrome. No network permission or CAPTCHA solving. The exact test label is `DemoUsername123`; the service is not origin-restricted. Use only your own test page and disable the service after testing.

## APK
Open Actions > Build debug APK and download the artifact after a successful run. Extract app-debug.apk.

## Test
Install the APK, open the app, enable Chrome Demo Autofill in accessibility settings, and open index.html hosted on your own server in Chrome. Tap the demo field. The other field should remain unchanged. Chrome accessibility mappings can vary; not tested on a physical device.
