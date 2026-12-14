package com.dhananjay.relay10;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity{
    private WebView w;
    private SpeechRecognizer recognizer;
    private static final int REQ_MIC = 1001;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        w=new WebView(this); setContentView(w);
        WebSettings s=w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        w.setWebViewClient(new WebViewClient());
        w.addJavascriptInterface(new VoiceBridge(), "AndroidVoice");
        w.loadUrl("file:///android_asset/Index.html");
    }
    public class VoiceBridge{
        @JavascriptInterface public void startListening(){
            runOnUiThread(() -> {
                if(checkSelfPermission(Manifest.permission.RECORD_AUDIO)!=PackageManager.PERMISSION_GRANTED){
                    requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, REQ_MIC); return;
                }
                startRecognizer();
            });
        }
        @JavascriptInterface public boolean hasNativeVoice(){ return SpeechRecognizer.isRecognitionAvailable(MainActivity.this); }
    }
    private void startRecognizer(){
        if(recognizer!=null){ try{recognizer.destroy();}catch(Exception ignored){} }
        recognizer=SpeechRecognizer.createSpeechRecognizer(this);
        recognizer.setRecognitionListener(new RecognitionListener(){
            public void onReadyForSpeech(Bundle p){} public void onBeginningOfSpeech(){} public void onRmsChanged(float v){} public void onBufferReceived(byte[] b){} public void onEndOfSpeech(){}
            public void onError(int e){ runOnUiThread(() -> Toast.makeText(MainActivity.this,"Voice error: "+e,Toast.LENGTH_SHORT).show()); }
            public void onResults(Bundle r){
                ArrayList<String> list=r.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if(list!=null && !list.isEmpty()){
                    String txt=list.get(0).replace("'","\\'");
                    runOnUiThread(() -> w.evaluateJavascript("handleVoice('"+txt.toLowerCase()+"')", null));
                }
            }
            public void onPartialResults(Bundle p){} public void onEvent(int e, Bundle b){}
        });
        Intent intent=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Say Relay 1 on, Fan on, All off");
        recognizer.startListening(intent);
    }
    public void onRequestPermissionsResult(int code, String[] perms, int[] res){
        super.onRequestPermissionsResult(code, perms, res);
        if(code==REQ_MIC && res.length>0 && res[0]==PackageManager.PERMISSION_GRANTED) startRecognizer();
        else if(code==REQ_MIC) Toast.makeText(this,"Mic permission needed for voice",Toast.LENGTH_SHORT).show();
    }
    protected void onDestroy(){ if(recognizer!=null) recognizer.destroy(); super.onDestroy(); }
}
