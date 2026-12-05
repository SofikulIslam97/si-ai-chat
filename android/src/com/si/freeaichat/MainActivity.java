package com.si.freeaichat;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.speech.RecognizerIntent;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends Activity {
    private WebView web;
    private ValueCallback<Uri[]> fileCallback;
    private Uri cameraUri;
    private static final int REQ_FILE = 1001;
    private static final int REQ_CAMERA = 1002;
    private static final int REQ_VOICE = 1003;

    /* Voice bridge: the page calls SIVoice.start("bn-BD" | "en-US");
       results come back through window.__siVoiceResult / __siVoiceError. */
    public class VoiceBridge {
        @JavascriptInterface
        public void start(final String lang) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    try {
                        Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
                        if (lang != null && lang.length() > 0) {
                            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, lang);
                        }
                        i.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now");
                        startActivityForResult(i, REQ_VOICE);
                    } catch (Exception e) {
                        pushVoiceError("unavailable");
                    }
                }
            });
        }
    }

    private void pushVoiceResult(String text) {
        if (web == null) return;
        web.evaluateJavascript("window.__siVoiceResult && window.__siVoiceResult(" + JSONObject.quote(text) + ")", null);
    }

    private void pushVoiceError(String code) {
        if (web == null) return;
        web.evaluateJavascript("window.__siVoiceError && window.__siVoiceError(" + JSONObject.quote(code) + ")", null);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        web.addJavascriptInterface(new VoiceBridge(), "SIVoice");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url.startsWith("file://")) {
                    return false; // stay inside the app
                }
                // Provider key pages etc. open in the phone's browser
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (Exception e) {
                    // if no browser can take it, load inside
                    view.loadUrl(url);
                }
                return true;
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, FileChooserParams params) {
                if (fileCallback != null) {
                    fileCallback.onReceiveValue(null);
                }
                fileCallback = callback;

                boolean capture = false;
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        capture = params.isCaptureEnabled();
                    } catch (Exception e) {
                        capture = false;
                    }
                }
                if (capture) {
                    // Camera: write into MediaStore so no FileProvider is needed
                    try {
                        ContentValues values = new ContentValues();
                        values.put(MediaStore.Images.Media.TITLE, "SI_" + System.currentTimeMillis());
                        values.put(MediaStore.Images.Media.DESCRIPTION, "SI AI Chat photo");
                        cameraUri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                        Intent cam = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        if (cameraUri != null && cam.resolveActivity(getPackageManager()) != null) {
                            cam.putExtra(MediaStore.EXTRA_OUTPUT, cameraUri);
                            startActivityForResult(cam, REQ_CAMERA);
                            return true;
                        }
                    } catch (Exception e) {
                        // fall through to the normal chooser
                    }
                    cameraUri = null;
                }
                try {
                    Intent intent;
                    if (Build.VERSION.SDK_INT >= 26) {
                        intent = params.createIntent();
                    } else {
                        intent = new Intent(Intent.ACTION_GET_CONTENT);
                        intent.addCategory(Intent.CATEGORY_OPENABLE);
                        String type = "*/*";
                        String[] acc = params.getAcceptTypes();
                        if (acc != null) {
                            for (String a : acc) {
                                if (a != null && a.contains("image")) { type = "image/*"; break; }
                                if (a != null && a.contains("video")) { type = "video/*"; break; }
                            }
                        }
                        intent.setType(type);
                        if (params.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE) {
                            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                        }
                    }
                    startActivityForResult(intent, REQ_FILE);
                } catch (Exception e) {
                    if (fileCallback != null) {
                        fileCallback.onReceiveValue(null);
                        fileCallback = null;
                    }
                    return false;
                }
                return true;
            }
        });
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_FILE || requestCode == REQ_CAMERA) {
            if (fileCallback == null) return;
            Uri[] out = null;
            if (resultCode == RESULT_OK) {
                if (requestCode == REQ_CAMERA && cameraUri != null && (data == null || data.getData() == null)) {
                    out = new Uri[]{cameraUri};
                } else if (data != null) {
                    if (data.getClipData() != null) {
                        int n = data.getClipData().getItemCount();
                        out = new Uri[n];
                        for (int k = 0; k < n; k++) {
                            out[k] = data.getClipData().getItemAt(k).getUri();
                        }
                    } else if (data.getData() != null) {
                        out = new Uri[]{data.getData()};
                    }
                }
            }
            fileCallback.onReceiveValue(out);
            fileCallback = null;
            cameraUri = null;
        } else if (requestCode == REQ_VOICE) {
            if (resultCode == RESULT_OK && data != null) {
                ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                if (results != null && !results.isEmpty()) {
                    pushVoiceResult(results.get(0));
                    return;
                }
            }
            pushVoiceError("cancelled");
        }
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
