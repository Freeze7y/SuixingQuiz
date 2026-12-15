package cn.suixing.study;
import android.app.*;import android.os.*;import android.content.*;import android.net.*;import android.webkit.*;
public class Main extends Activity{
 WebView w; ValueCallback<Uri[]> cb;
 public void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);WebSettings z=w.getSettings();z.setJavaScriptEnabled(true);z.setDomStorageEnabled(true);z.setAllowFileAccess(false);
 w.setWebViewClient(new WebViewClient(){
 public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}
 public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){try{if(r.getUrl().toString().equals("https://study.invalid/"))return new WebResourceResponse("text/html","UTF-8",getAssets().open("index.html"));}catch(Exception e){}return null;}});
 w.setWebChromeClient(new WebChromeClient(){public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){if(cb!=null)cb.onReceiveValue(null);cb=c;try{startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_ALLOW_MULTIPLE,true).setType("*/*"),1);}catch(ActivityNotFoundException ex){cb.onReceiveValue(null);cb=null;android.widget.Toast.makeText(Main.this,"无法打开系统文件选择器",android.widget.Toast.LENGTH_SHORT).show();}return true;}});
 w.loadUrl("https://study.invalid/");}
 protected void onActivityResult(int r,int result,Intent data){super.onActivityResult(r,result,data);if(cb!=null){Uri[] files=null;if(result==RESULT_OK&&data!=null){ClipData clip=data.getClipData();if(clip!=null){files=new Uri[clip.getItemCount()];for(int i=0;i<files.length;i++)files[i]=clip.getItemAt(i).getUri();}else if(data.getData()!=null)files=new Uri[]{data.getData()};}cb.onReceiveValue(files);cb=null;}}
 public void onBackPressed(){w.evaluateJavascript("if(s||page!==-1&&b){$('back').click();true}else{false}",v->{if(!"true".equals(v))moveTaskToBack(true);});}
}


