package defpackage;

import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.car.app.navigation.model.Maneuver;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ebsk extends ebsf {
    public final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebsk(ebsm ebsmVar) {
        super(ebsmVar, ebsmVar);
        this.a = new ArrayList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0376  */
    @Override // defpackage.ebsf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final WebResourceResponse e(Uri uri) throws IOException {
        WebResourceResponse webResourceResponse;
        String strGuessContentTypeFromName;
        Iterator it = this.a.iterator();
        do {
            webResourceResponse = null;
            if (it.hasNext()) {
                Iterator it2 = ((ppq) it.next()).a.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ppp pppVar = (ppp) it2.next();
                        ppo ppoVar = (!uri.getScheme().equals("http") && (uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(pppVar.a) && uri.getPath().startsWith(pppVar.b)) ? pppVar.c : null;
                        if (ppoVar != null) {
                            String strReplaceFirst = uri.getPath().replaceFirst(pppVar.b, "");
                            try {
                                pqf pqfVar = ppoVar.a;
                                char c = '/';
                                String strSubstring = (strReplaceFirst.length() <= 1 || strReplaceFirst.charAt(0) != '/') ? strReplaceFirst : strReplaceFirst.substring(1);
                                InputStream inputStreamOpen = pqfVar.a.getAssets().open(strSubstring, 2);
                                if (strSubstring.endsWith(".svgz")) {
                                    inputStreamOpen = new GZIPInputStream(inputStreamOpen);
                                }
                                if (strReplaceFirst != null) {
                                    strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(strReplaceFirst);
                                    if (strGuessContentTypeFromName == null) {
                                        int iLastIndexOf = strReplaceFirst.lastIndexOf(46);
                                        if (iLastIndexOf != -1) {
                                            String lowerCase = strReplaceFirst.substring(iLastIndexOf + 1).toLowerCase();
                                            switch (lowerCase.hashCode()) {
                                                case 3315:
                                                    if (!lowerCase.equals("gz")) {
                                                        c = 65535;
                                                        break;
                                                    } else {
                                                        c = '*';
                                                        break;
                                                    }
                                                case 3401:
                                                    if (lowerCase.equals("js")) {
                                                        c = '!';
                                                        break;
                                                    }
                                                    break;
                                                case 97669:
                                                    if (!lowerCase.equals("bmp")) {
                                                    }
                                                    break;
                                                case 98819:
                                                    if (lowerCase.equals("css")) {
                                                        c = 27;
                                                        break;
                                                    }
                                                    break;
                                                case 102340:
                                                    if (lowerCase.equals("gif")) {
                                                        c = 14;
                                                        break;
                                                    }
                                                    break;
                                                case 103649:
                                                    if (lowerCase.equals("htm")) {
                                                        c = 29;
                                                        break;
                                                    }
                                                    break;
                                                case 104085:
                                                    if (lowerCase.equals("ico")) {
                                                        c = '(';
                                                        break;
                                                    }
                                                    break;
                                                case 105441:
                                                    if (lowerCase.equals("jpg")) {
                                                        c = 16;
                                                        break;
                                                    }
                                                    break;
                                                case 106458:
                                                    if (lowerCase.equals("m4a")) {
                                                        c = '\r';
                                                        break;
                                                    }
                                                    break;
                                                case 106479:
                                                    if (lowerCase.equals("m4v")) {
                                                        c = '%';
                                                        break;
                                                    }
                                                    break;
                                                case 108089:
                                                    if (lowerCase.equals("mht")) {
                                                        c = 25;
                                                        break;
                                                    }
                                                    break;
                                                case 108150:
                                                    if (lowerCase.equals("mjs")) {
                                                        c = '\"';
                                                        break;
                                                    }
                                                    break;
                                                case 108272:
                                                    if (lowerCase.equals("mp3")) {
                                                        c = 3;
                                                        break;
                                                    }
                                                    break;
                                                case 108273:
                                                    if (lowerCase.equals("mp4")) {
                                                        c = '$';
                                                        break;
                                                    }
                                                    break;
                                                case 108324:
                                                    if (lowerCase.equals("mpg")) {
                                                        c = 2;
                                                        break;
                                                    }
                                                    break;
                                                case 109961:
                                                    if (lowerCase.equals("oga")) {
                                                        c = '\n';
                                                        break;
                                                    }
                                                    break;
                                                case 109967:
                                                    if (lowerCase.equals("ogg")) {
                                                        c = '\t';
                                                        break;
                                                    }
                                                    break;
                                                case 109973:
                                                    if (lowerCase.equals("ogm")) {
                                                        c = '\'';
                                                        break;
                                                    }
                                                    break;
                                                case 109982:
                                                    if (lowerCase.equals("ogv")) {
                                                        c = '&';
                                                        break;
                                                    }
                                                    break;
                                                case 110834:
                                                    if (lowerCase.equals("pdf")) {
                                                        c = '-';
                                                        break;
                                                    }
                                                    break;
                                                case 111030:
                                                    if (lowerCase.equals("pjp")) {
                                                        c = 19;
                                                        break;
                                                    }
                                                    break;
                                                case 111145:
                                                    if (lowerCase.equals("png")) {
                                                        c = 20;
                                                        break;
                                                    }
                                                    break;
                                                case 114276:
                                                    if (lowerCase.equals("svg")) {
                                                        c = 22;
                                                        break;
                                                    }
                                                    break;
                                                case 114791:
                                                    if (lowerCase.equals("tgz")) {
                                                        c = '+';
                                                        break;
                                                    }
                                                    break;
                                                case 114833:
                                                    if (lowerCase.equals("tif")) {
                                                        c = '1';
                                                        break;
                                                    }
                                                    break;
                                                case 117484:
                                                    if (lowerCase.equals("wav")) {
                                                        c = '\f';
                                                        break;
                                                    }
                                                    break;
                                                case 118660:
                                                    if (lowerCase.equals("xht")) {
                                                        c = 6;
                                                        break;
                                                    }
                                                    break;
                                                case 118807:
                                                    if (lowerCase.equals("xml")) {
                                                        c = '#';
                                                        break;
                                                    }
                                                    break;
                                                case 120609:
                                                    if (lowerCase.equals("zip")) {
                                                        c = '.';
                                                        break;
                                                    }
                                                    break;
                                                case 3000872:
                                                    if (lowerCase.equals("apng")) {
                                                        c = 21;
                                                        break;
                                                    }
                                                    break;
                                                case 3145576:
                                                    if (lowerCase.equals("flac")) {
                                                        c = '\b';
                                                        break;
                                                    }
                                                    break;
                                                case 3213227:
                                                    if (lowerCase.equals("html")) {
                                                        c = 28;
                                                        break;
                                                    }
                                                    break;
                                                case 3259225:
                                                    if (lowerCase.equals("jfif")) {
                                                        c = 17;
                                                        break;
                                                    }
                                                    break;
                                                case 3268712:
                                                    if (lowerCase.equals("jpeg")) {
                                                        c = 15;
                                                        break;
                                                    }
                                                    break;
                                                case 3271912:
                                                    if (lowerCase.equals("json")) {
                                                        c = ',';
                                                        break;
                                                    }
                                                    break;
                                                case 3358085:
                                                    if (lowerCase.equals("mpeg")) {
                                                        c = 1;
                                                        break;
                                                    }
                                                    break;
                                                case 3418175:
                                                    if (lowerCase.equals("opus")) {
                                                        c = 11;
                                                        break;
                                                    }
                                                    break;
                                                case 3529614:
                                                    if (lowerCase.equals("shtm")) {
                                                        c = 31;
                                                        break;
                                                    }
                                                    break;
                                                case 3542678:
                                                    if (lowerCase.equals("svgz")) {
                                                        c = 23;
                                                        break;
                                                    }
                                                    break;
                                                case 3559925:
                                                    if (lowerCase.equals("tiff")) {
                                                        c = '0';
                                                        break;
                                                    }
                                                    break;
                                                case 3642020:
                                                    if (lowerCase.equals("wasm")) {
                                                        c = 4;
                                                        break;
                                                    }
                                                    break;
                                                case 3645337:
                                                    if (lowerCase.equals("webm")) {
                                                        c = 0;
                                                        break;
                                                    }
                                                    break;
                                                case 3645340:
                                                    if (lowerCase.equals("webp")) {
                                                        c = 24;
                                                        break;
                                                    }
                                                    break;
                                                case 3655064:
                                                    if (lowerCase.equals("woff")) {
                                                        c = ')';
                                                        break;
                                                    }
                                                    break;
                                                case 3678569:
                                                    if (lowerCase.equals("xhtm")) {
                                                        c = 7;
                                                        break;
                                                    }
                                                    break;
                                                case 96488848:
                                                    if (lowerCase.equals("ehtml")) {
                                                        c = ' ';
                                                        break;
                                                    }
                                                    break;
                                                case 103877016:
                                                    if (lowerCase.equals("mhtml")) {
                                                        c = 26;
                                                        break;
                                                    }
                                                    break;
                                                case 106703064:
                                                    if (lowerCase.equals("pjpeg")) {
                                                        c = 18;
                                                        break;
                                                    }
                                                    break;
                                                case 109418142:
                                                    if (lowerCase.equals("shtml")) {
                                                        c = 30;
                                                        break;
                                                    }
                                                    break;
                                                case 114035747:
                                                    if (lowerCase.equals("xhtml")) {
                                                        c = 5;
                                                        break;
                                                    }
                                                    break;
                                            }
                                            switch (c) {
                                                case 0:
                                                    strGuessContentTypeFromName = "video/webm";
                                                    break;
                                                case 1:
                                                case 2:
                                                    strGuessContentTypeFromName = "video/mpeg";
                                                    break;
                                                case 3:
                                                    strGuessContentTypeFromName = "audio/mpeg";
                                                    break;
                                                case 4:
                                                    strGuessContentTypeFromName = "application/wasm";
                                                    break;
                                                case 5:
                                                case 6:
                                                case 7:
                                                    strGuessContentTypeFromName = "application/xhtml+xml";
                                                    break;
                                                case '\b':
                                                    strGuessContentTypeFromName = "audio/flac";
                                                    break;
                                                case '\t':
                                                case '\n':
                                                case 11:
                                                    strGuessContentTypeFromName = "audio/ogg";
                                                    break;
                                                case '\f':
                                                    strGuessContentTypeFromName = "audio/wav";
                                                    break;
                                                case '\r':
                                                    strGuessContentTypeFromName = "audio/x-m4a";
                                                    break;
                                                case 14:
                                                    strGuessContentTypeFromName = "image/gif";
                                                    break;
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                    strGuessContentTypeFromName = "image/jpeg";
                                                    break;
                                                case 20:
                                                    strGuessContentTypeFromName = "image/png";
                                                    break;
                                                case 21:
                                                    strGuessContentTypeFromName = "image/apng";
                                                    break;
                                                case 22:
                                                case 23:
                                                    strGuessContentTypeFromName = "image/svg+xml";
                                                    break;
                                                case 24:
                                                    strGuessContentTypeFromName = "image/webp";
                                                    break;
                                                case 25:
                                                case 26:
                                                    strGuessContentTypeFromName = "multipart/related";
                                                    break;
                                                case 27:
                                                    strGuessContentTypeFromName = "text/css";
                                                    break;
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case ' ':
                                                    strGuessContentTypeFromName = "text/html";
                                                    break;
                                                case '!':
                                                case '\"':
                                                    strGuessContentTypeFromName = "text/javascript";
                                                    break;
                                                case '#':
                                                    strGuessContentTypeFromName = "text/xml";
                                                    break;
                                                case '$':
                                                case '%':
                                                    strGuessContentTypeFromName = "video/mp4";
                                                    break;
                                                case '&':
                                                case Maneuver.TYPE_DESTINATION /* 39 */:
                                                    strGuessContentTypeFromName = "video/ogg";
                                                    break;
                                                case '(':
                                                    strGuessContentTypeFromName = "image/x-icon";
                                                    break;
                                                case ')':
                                                    strGuessContentTypeFromName = "application/font-woff";
                                                    break;
                                                case '*':
                                                case '+':
                                                    strGuessContentTypeFromName = "application/gzip";
                                                    break;
                                                case ',':
                                                    strGuessContentTypeFromName = "application/json";
                                                    break;
                                                case '-':
                                                    strGuessContentTypeFromName = "application/pdf";
                                                    break;
                                                case '.':
                                                    strGuessContentTypeFromName = "application/zip";
                                                    break;
                                                case '/':
                                                    strGuessContentTypeFromName = "image/bmp";
                                                    break;
                                                case '0':
                                                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                                                    strGuessContentTypeFromName = "image/tiff";
                                                    break;
                                            }
                                        }
                                        strGuessContentTypeFromName = null;
                                    }
                                    if (strGuessContentTypeFromName == null) {
                                        strGuessContentTypeFromName = "text/plain";
                                    }
                                    webResourceResponse = new WebResourceResponse(strGuessContentTypeFromName, null, inputStreamOpen);
                                } else {
                                    strGuessContentTypeFromName = null;
                                    if (strGuessContentTypeFromName == null) {
                                    }
                                    webResourceResponse = new WebResourceResponse(strGuessContentTypeFromName, null, inputStreamOpen);
                                }
                            } catch (IOException e) {
                                Log.e("WebViewAssetLoader", "Error opening asset path: ".concat(String.valueOf(strReplaceFirst)), e);
                                webResourceResponse = new WebResourceResponse(null, null, null);
                            }
                        }
                    }
                }
            }
            return webResourceResponse;
        } while (webResourceResponse == null);
        return webResourceResponse;
    }
}
