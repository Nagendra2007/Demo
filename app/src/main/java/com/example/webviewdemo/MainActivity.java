package com.example.webviewdemo;

import android.app.Activity;
import android.os.Bundle;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.*;
import android.webkit.*;
import android.graphics.Color;

public class MainActivity extends Activity {
    private WebView web;
    private EditText address;
    private TextView status;
    private String requested;
    private boolean local = true;
    private static final String LOCAL = "https://demo.invalid/";
    private boolean ready = false;
    private static final String HTML = "<!doctype html><html><head><meta name='viewport' content='width=device-width,initial-scale=1'><style>body{font:18px system-ui;padding:20px;color:#172033;background:#f6f8fb}input{box-sizing:border-box;width:100%;font:inherit;padding:14px;border:1px solid #b9c4d6;border-radius:10px;background:white}label{display:block;margin:20px 0 8px}small{color:#536176}</style></head><body><h2>Form demo</h2><p>JavaScript fills only the marked field. The second field stays empty.</p><label for='demo'>Demo text</label><input id='demo' type='text' data-demo-autofill='true' aria-label='DemoUsername123' placeholder='DemoUsername123' autocomplete='off'><label for='other'>Other field</label><input id='other' type='text' placeholder='Not targeted'><p><small>No CAPTCHA solving, no form submission.</small></p></body></html>";
    private static final String FILL = "(function(){const e=document.querySelector('input[type=text][data-demo-autofill=true][aria-label=DemoUsername123]');if(!e)return \"FIELD_NOT_FOUND\";if(e.disabled||e.readOnly)return \"NOT_EDITABLE\";if(e.value)return e.value===\"Hello World\"?\"ALREADY_FILLED\":\"FIELD_NOT_EMPTY\";const s=Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value').set;s.call(e,'Hello World');e.dispatchEvent(new Event('input',{bubbles:true}));e.dispatchEvent(new Event('change',{bubbles:true}));return e.value===\"Hello World\"?\"FILLED\":\"VALUE_REJECTED\";})()";
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL);
        int p = (int)(16 * getResources().getDisplayMetrics().density);
        layout.setPadding(p,p,p,p);
        layout.setOnApplyWindowInsetsListener((v,insets)-> {
            android.graphics.Insets bars = android.os.Build.VERSION.SDK_INT >= 30 ? insets.getInsets(android.view.WindowInsets.Type.systemBars()) : null;
            if(bars!=null) v.setPadding(p+bars.left,p+bars.top,p+bars.right,p+bars.bottom);
            return insets;
        });
        TextView title = new TextView(this); title.setText("WebView Form Demo");title.setTextSize(24);layout.addView(title);
        address = new EditText(this);address.setSingleLine(true);address.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_URI);address.setHint("Your HTTPS test page");layout.addView(address);
        Button open = new Button(this);open.setText("Open your test page");layout.addView(open);
        LinearLayout row = new LinearLayout(this);
        Button fill = new Button(this);fill.setText("Fill demo field");row.addView(fill,new LinearLayout.LayoutParams(0,-2,1));
        Button reset = new Button(this);reset.setText("Reset demo");row.addView(reset,new LinearLayout.LayoutParams(0,-2,1));layout.addView(row);
        status = new TextView(this);status.setTextColor(Color.rgb(45,75,110));layout.addView(status);
        web = new WebView(this);layout.addView(web,new LinearLayout.LayoutParams(-1,0,1));
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setAllowFileAccess(false);
        web.getSettings().setAllowContentAccess(false);
        web.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest req){
                if(!req.isForMainFrame()) return false;
                String scheme=req.getUrl().getScheme();
                return !"https".equalsIgnoreCase(scheme);
            }
            @Override public void onPageFinished(WebView view,String url){
                ready = requested != null && requested.equals(url);
                if(local && ready) fillField();
                else if(ready) status.setText("Page ready. Tap Fill demo field.");
                else status.setText("Page changed. Autofill disabled: " + url);
            }
        });
        open.setOnClickListener(v->{
            String url=address.getText().toString().trim();
            Uri uri=Uri.parse(url);
            if(!"https".equalsIgnoreCase(uri.getScheme())||uri.getHost()==null||uri.getUserInfo()!=null){status.setText("Enter a valid HTTPS URL.");return;}
            if(uri.getPath()==null||uri.getPath().isEmpty()) uri=uri.buildUpon().path("/").build();
            requested=uri.toString();local=false;ready=false;status.setText("Loading your test page…");web.loadUrl(requested);
        });
        fill.setOnClickListener(v->fillField());
        reset.setOnClickListener(v->loadDemo());
        setContentView(layout);loadDemo();
    }
    private void loadDemo(){
        web.stopLoading();
        local=true;ready=false;requested=LOCAL;
        status.setText("Loading offline test…");
        web.loadDataWithBaseURL(LOCAL,HTML,"text/html","UTF-8",LOCAL);
    }
    private void fillField(){
        String url=web.getUrl();
        if(!ready || url==null || !url.equals(requested)){status.setText("Page not ready or URL mismatch: "+url);return;}
        String script = "(location.href === "+org.json.JSONObject.quote(requested)+") ? "+FILL+" : 'URL_MISMATCH'";
        web.evaluateJavascript(script,result->{
            if("\"FILLED\"".equals(result)) status.setText("Success: filled Hello World.");
            else if("\"ALREADY_FILLED\"".equals(result)) status.setText("Already filled: Hello World.");
            else status.setText("Autofill result: "+result);
        });
    }
    @Override protected void onDestroy(){if(web!=null)web.destroy();super.onDestroy();}
}
