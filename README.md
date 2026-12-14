# WebView Form Demo

This version uses Android WebView, not Chrome or an AccessibilityService. No sensitive permissions, no CAPTCHA recognition, no automatic submission. The original accessibility version is preserved on branch accessibility-original.

## Try it
Install the APK from Actions > Build debug APK > webview-demo-apk. The built-in offline test page automatically fills its marked text field with Hello World. Tap Reset demo to repeat. To test your own HTTPS webpage, enter its URL, tap Open, then tap Fill demo field. The app only fills an empty, enabled, ordinary text input explicitly marked data-demo-autofill="true" and aria-label="DemoUsername123". The loaded URL must match the requested URL; redirects to other pages are not filled. Never use this for password or CAPTCHA fields. No data is sent to a separate server.

The only requested permission is INTERNET, for user-entered HTTPS pages. No JavaScript bridge, file access, or accessibility service.
